/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package com.pm.patient_service.exception;

/**
 *
 * @author DangNguyen
 */
public class PatientNotFoundException extends RuntimeException {

    /**
     * Creates a new instance of <code>PatientNotFoundException</code> without
     * detail message.
     */
    public PatientNotFoundException() {
    }

    /**
     * Constructs an instance of <code>PatientNotFoundException</code> with the
     * specified detail message.
     *
     * @param msg the detail message.
     */
    public PatientNotFoundException(String msg) {
        super(msg);
    }
}
