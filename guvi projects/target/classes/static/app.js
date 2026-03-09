const API_BASE = '/api';

const courseForm = document.getElementById('course-form');
const courseIdInput = document.getElementById('course-id');
const courseNameInput = document.getElementById('course-name');
const courseDurationInput = document.getElementById('course-duration');
const courseInstructorInput = document.getElementById('course-instructor');
const courseFeeInput = document.getElementById('course-fee');
const courseSeatsInput = document.getElementById('course-seats');
const coursesTbody = document.getElementById('courses-tbody');

const studentForm = document.getElementById('student-form');
const studentIdInput = document.getElementById('student-id');
const studentNameInput = document.getElementById('student-name');
const studentEmailInput = document.getElementById('student-email');
const studentPhoneInput = document.getElementById('student-phone');
const studentCourseSelect = document.getElementById('student-course');
const studentStatusSelect = document.getElementById('student-status');
const studentsTbody = document.getElementById('students-tbody');

const filterCourseSelect = document.getElementById('filter-course');
const searchNameInput = document.getElementById('search-name');
const applyFiltersBtn = document.getElementById('apply-filters');

const messageDiv = document.getElementById('message');

document.getElementById('course-reset').addEventListener('click', resetCourseForm);
document.getElementById('student-reset').addEventListener('click', resetStudentForm);

function showMessage(text, type = 'success') {
    messageDiv.textContent = text;
    messageDiv.className = 'message ' + type;
    if (text) {
        setTimeout(() => {
            messageDiv.textContent = '';
            messageDiv.className = 'message';
        }, 4000);
    }
}

async function fetchJson(url, options = {}) {
    const res = await fetch(url, {
        headers: { 'Content-Type': 'application/json' },
        ...options
    });
    if (!res.ok) {
        let errText = 'Error ' + res.status;
        try {
            const data = await res.json();
            if (data.error) errText = data.error;
            if (data.errors) errText = Object.values(data.errors).join(', ');
        } catch (e) {}
        throw new Error(errText);
    }
    if (res.status === 204) return null;
    return res.json();
}

// COURSES

async function loadCourses() {
    try {
        const courses = await fetchJson(`${API_BASE}/courses`);
        renderCourses(courses);
        populateCourseSelects(courses);
    } catch (e) {
        showMessage(e.message, 'error');
    }
}

function renderCourses(courses) {
    coursesTbody.innerHTML = '';
    courses.forEach(c => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>${c.id}</td>
            <td>${c.name}</td>
            <td>${c.durationWeeks}</td>
            <td>${c.availableSeats}</td>
            <td>
              <button onclick="editCourse(${c.id})">Edit</button>
              <button onclick="deleteCourse(${c.id})">Delete</button>
            </td>
        `;
        coursesTbody.appendChild(tr);
    });
}

function populateCourseSelects(courses) {
    studentCourseSelect.innerHTML = '';
    filterCourseSelect.innerHTML = '<option value=\"\">Filter by course</option>';
    courses.forEach(c => {
        const opt1 = document.createElement('option');
        opt1.value = c.id;
        opt1.textContent = `${c.name} (${c.availableSeats} seats)`;
        studentCourseSelect.appendChild(opt1);

        const opt2 = document.createElement('option');
        opt2.value = c.id;
        opt2.textContent = c.name;
        filterCourseSelect.appendChild(opt2);
    });
}

courseForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    if (!courseNameInput.value.trim() || !courseDurationInput.value || !courseSeatsInput.value) {
        showMessage('Course name, duration, and seats are required', 'error');
        return;
    }
    const payload = {
        name: courseNameInput.value.trim(),
        durationWeeks: Number(courseDurationInput.value),
        instructorName: courseInstructorInput.value.trim(),
        fee: courseFeeInput.value ? Number(courseFeeInput.value) : 0,
        availableSeats: Number(courseSeatsInput.value)
    };

    const id = courseIdInput.value;
    try {
        if (id) {
            await fetchJson(`${API_BASE}/courses/${id}`, {
                method: 'PUT',
                body: JSON.stringify(payload)
            });
            showMessage('Course updated');
        } else {
            await fetchJson(`${API_BASE}/courses`, {
                method: 'POST',
                body: JSON.stringify(payload)
            });
            showMessage('Course created');
        }
        resetCourseForm();
        await loadCourses();
    } catch (e2) {
        showMessage(e2.message, 'error');
    }
});

function resetCourseForm() {
    courseIdInput.value = '';
    courseForm.reset();
}

window.editCourse = async function (id) {
    try {
        const c = await fetchJson(`${API_BASE}/courses/${id}`);
        courseIdInput.value = c.id;
        courseNameInput.value = c.name;
        courseDurationInput.value = c.durationWeeks;
        courseInstructorInput.value = c.instructorName || '';
        courseFeeInput.value = c.fee || '';
        courseSeatsInput.value = c.availableSeats;
    } catch (e) {
        showMessage(e.message, 'error');
    }
};

window.deleteCourse = async function (id) {
    if (!confirm('Delete course?')) return;
    try {
        await fetchJson(`${API_BASE}/courses/${id}`, { method: 'DELETE' });
        showMessage('Course deleted');
        await loadCourses();
        await loadStudents();
    } catch (e) {
        showMessage(e.message, 'error');
    }
};

// STUDENTS

studentForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const email = studentEmailInput.value.trim();
    const name = studentNameInput.value.trim();
    const courseId = studentCourseSelect.value;

    if (!name || !email || !courseId) {
        showMessage('Student name, email, and course are required', 'error');
        return;
    }

    const emailRegex = /^[A-Za-z0-9+_.-]+@(.+)$/;
    if (!emailRegex.test(email)) {
        showMessage('Invalid email format', 'error');
        return;
    }

    const payload = {
        name,
        email,
        phone: studentPhoneInput.value.trim(),
        courseId: Number(courseId),
        active: studentStatusSelect.value === 'true'
    };

    const id = studentIdInput.value;
    try {
        if (id) {
            await fetchJson(`${API_BASE}/students/${id}`, {
                method: 'PUT',
                body: JSON.stringify(payload)
            });
            showMessage('Student updated');
        } else {
            await fetchJson(`${API_BASE}/students`, {
                method: 'POST',
                body: JSON.stringify(payload)
            });
            showMessage('Student created');
        }
        resetStudentForm();
        await loadStudents();
        await loadCourses();
    } catch (e2) {
        showMessage(e2.message, 'error');
    }
});

function resetStudentForm() {
    studentIdInput.value = '';
    studentForm.reset();
    studentStatusSelect.value = 'true';
}

async function loadStudents(query = {}) {
    const params = new URLSearchParams();
    if (query.name) params.append('name', query.name);
    if (query.courseId) params.append('courseId', query.courseId);

    try {
        const students = await fetchJson(`${API_BASE}/students?${params.toString()}`);
        renderStudents(students);
    } catch (e) {
        showMessage(e.message, 'error');
    }
}

function renderStudents(students) {
    studentsTbody.innerHTML = '';
    students.forEach(s => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>${s.id}</td>
            <td>${s.name}</td>
            <td>${s.email}</td>
            <td>${s.registeredCourse ? s.registeredCourse.name : ''}</td>
            <td>${s.active ? 'Active' : 'Inactive'}</td>
            <td>
              <button onclick="editStudent(${s.id})">Edit</button>
              <button onclick="deleteStudent(${s.id})">Delete</button>
            </td>
        `;
        studentsTbody.appendChild(tr);
    });
}

window.editStudent = async function (id) {
    try {
        const s = await fetchJson(`${API_BASE}/students/${id}`);
        studentIdInput.value = s.id;
        studentNameInput.value = s.name;
        studentEmailInput.value = s.email;
        studentPhoneInput.value = s.phone || '';
        studentCourseSelect.value = s.registeredCourse ? s.registeredCourse.id : '';
        studentStatusSelect.value = s.active ? 'true' : 'false';
    } catch (e) {
        showMessage(e.message, 'error');
    }
};

window.deleteStudent = async function (id) {
    if (!confirm('Delete student?')) return;
    try {
        await fetchJson(`${API_BASE}/students/${id}`, { method: 'DELETE' });
        showMessage('Student deleted');
        await loadStudents();
        await loadCourses();
    } catch (e) {
        showMessage(e.message, 'error');
    }
};

// FILTERS

applyFiltersBtn.addEventListener('click', () => {
    const name = searchNameInput.value.trim();
    const courseId = filterCourseSelect.value;
    loadStudents({
        name: name || undefined,
        courseId: courseId || undefined
    });
});

// INITIAL LOAD
(async function init() {
    await loadCourses();
    await loadStudents();
})();

