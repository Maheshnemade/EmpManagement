
package com.Learn.EmpManagement.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;

        @Column(name = "first_name")
        private String firstname;

        @Column(name = "last_name")
        private String lastName;

        @Column(name = "email_id")
        private String email;

        @Column(name = "role")
        private String role;

        @Column(name = "department")
        private String department;

        public long getId() {
                return id;
        }

        public void setId(long id) {
                this.id = id;
        }

        public String getFirstname() {
                return firstname;
        }

        public void setFirstname(String firstname) {
                this.firstname = firstname;
        }

        public String getLastName() {
                return lastName;
        }

        public void setLastName(String lastName) {
                this.lastName = lastName;
        }

        public String getEmail() {
                return email;
        }

        public void setEmail(String email) {
                this.email = email;
        }

        public String getRole() {
                return role;
        }

        public void setRole(String role) {
                this.role = role;
        }

        public String getDepartment() {
                return department;
        }

        public void setDepartment(String department) {
                this.department = department;
        }

        public Employee(long id, String firstname, String lastName, String email) {
                this.id = id;
                this.firstname = firstname;
                this.lastName = lastName;
                this.email = email;
        }

        public Employee(long id, String firstname, String lastName,
                        String email, String role, String department) {
                this.id = id;
                this.firstname = firstname;
                this.lastName = lastName;
                this.email = email;
                this.role = role;
                this.department = department;
        }

        public Employee() {
        }
}
