<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <head>
        <title>${empty staff ? 'Add Staff' : (viewMode ? 'View Staff' : 'Edit Staff')}</title>
        <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    </head>
    <body>
        <div class="container">
            <h2 class="text-center mt-5">${empty staff ? 'Add New Staff' : (viewMode ? 'View Staff' : 'Edit Staff')}</h2>

            <!-- Error Message Display -->
            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger text-center" role="alert">
                    ${errorMessage}
                </div>
            </c:if>

            <form action="staff-crud" method="post">
                <input type="hidden" name="action" value="${empty staff ? 'create' : 'update'}">
                <c:if test="${not empty staff}">
                    <input type="hidden" name="staffID" value="${staff.staffID}">
                </c:if>

                <div class="form-group">
                    <label>Staff Code</label>
                    <input type="text"
                           class="form-control"
                           name="staffCode"
                           value="${staff.staffCode}"
                           maxlength="20"
                           ${viewMode ? 'readonly' : ''}
                           required>
                </div>    

                <div class="form-group">
                    <label for="fullName">Full Name</label>
                    <input type="text" class="form-control" id="fullName" name="fullName" value="${staff.fullName}" ${viewMode ? 'readonly' : ''} required maxlength="100">
                </div>

                <div class="form-group">
                    <label>Date of Birth</label>
                    <input type="date"
                           class="form-control"
                           name="dateOfBirth"
                           value="${staff.dateOfBirth}"
                           ${viewMode ? 'readonly' : ''}
                           required>
                </div>

                <div class="form-group">
                    <label>Gender</label><br>
                    <div class="form-check form-check-inline">
                        <input class="form-check-input" type="radio" name="gender" id="male" value="true" ${staff.gender ? 'checked' : ''} required ${viewMode ? 'disabled' : ''}>
                        <label class="form-check-label" for="male">Male</label>
                    </div>
                    <div class="form-check form-check-inline">
                        <input class="form-check-input" type="radio" name="gender" id="female" value="false" ${!staff.gender ? 'checked' : ''} ${viewMode ? 'disabled' : ''}>
                        <label class="form-check-label" for="female">Female</label>
                    </div>
                </div>
                <div class="form-group">
                    <label for="phoneNumber">Phone Number</label>
                    <input type="text" class="form-control" id="phoneNumber" name="phoneNumber" value="${staff.phoneNumber}"
                           ${viewMode ? 'readonly' : ''}
                           required
                           maxlength="10"
                           pattern="0[0-9]{9}"
                           title="Phone number must be 10 digits and start with 0.">
                </div>
                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" class="form-control" id="email" name="email" value="${staff.email}" ${viewMode ? 'readonly' : ''} required maxlength="100">
                </div>

                <div class="form-group">
                    <label>Department</label>
                    <input type="text"
                           class="form-control"
                           name="department"
                           value="${staff.department}"
                           ${viewMode ? 'readonly' : ''}
                           required>
                </div>

                <div class="form-group">
                    <label>Position</label>
                    <input type="text"
                           class="form-control"
                           name="position"
                           value="${staff.position}"
                           ${viewMode ? 'readonly' : ''}
                           required>
                </div>

                <div class="form-group">
                    <label>Salary</label>
                    <input type="number"
                           class="form-control"
                           name="salary"
                           value="${staff.salary}"
                           min="0"
                           max="1000000000"
                           step="1000"
                           ${viewMode ? 'readonly' : ''}
                           required>
                </div>

                <div class="form-group">
                    <label>Hire Date</label>
                    <input type="date"
                           class="form-control"
                           name="hireDate"
                           value="${staff.hireDate}"
                           ${viewMode ? 'readonly' : ''}
                           required>
                </div>


                <c:if test="${empty staff || staff.staffID == 0}">
                    <div class="form-group">
                        <label for="password">Password</label>
                        <input type="password" class="form-control" id="password" name="password" required maxlength="50">
                    </div>
                </c:if>
                <div class="form-group">
                    <label for="roleID">Role</label>
                    <select class="form-control" id="roleID" name="roleID" ${viewMode ? 'disabled' : ''} required>
                        <c:forEach var="role" items="${roleList}">
                            <option value="${role.roleID}" ${staff.role.roleID == role.roleID ? 'selected' : ''}>
                                ${role.roleName}
                            </option>
                        </c:forEach>
                    </select>
                </div>
                <div class="form-group">
                    <label>Status</label><br>
                    <div class="form-check form-check-inline">
                        <input class="form-check-input" type="radio" name="isActive" id="active" value="true" ${staff.isActive ? 'checked' : ''} ${viewMode ? 'disabled' : ''} required>
                        <label class="form-check-label" for="active">Active</label>
                    </div>
                    <div class="form-check form-check-inline">
                        <input class="form-check-input" type="radio" name="isActive" id="inactive" value="false" ${!staff.isActive ? 'checked' : ''} ${viewMode ? 'disabled' : ''}>
                        <label class="form-check-label" for="inactive">Inactive</label>
                    </div>
                </div>
                <c:if test="${!viewMode}">
    <button type="submit" class="btn btn-primary">
        ${empty staff ? 'Create' : 'Update'}
    </button>
</c:if>
                <a href="staff-list" class="btn btn-secondary">Cancel</a>
            </form>
        </div>
    </body>
</html>
