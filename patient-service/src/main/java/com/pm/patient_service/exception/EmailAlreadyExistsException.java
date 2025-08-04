/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package com.pm.patient_service.exception;

/**
 *
 * @author DangNguyen
 */
public class EmailAlreadyExistsException extends RuntimeException {

    /**
     * Creates a new instance of <code>EmailAlreadyExistsException</code>
     * without detail message.
     */
    public EmailAlreadyExistsException() {
    }

    /**
     * Constructs an instance of <code>EmailAlreadyExistsException</code> with
     * the specified detail message.
     *
     * @param msg the detail message.
     */
    public EmailAlreadyExistsException(String msg) {
        super(msg);
    }
}
