package com.assaabloy.mobilekeys.api;

import com.assaabloy.seos.access.apdu.StatusWord;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public enum ReaderConnectionInfoType {
    INFO_NO_INFO,
    INFO_NO_ERROR,
    INFO_APPLET_SELECT_FAILED,
    INFO_BYTES_REMAINING,
    INFO_CLA_NOT_SUPPORTED,
    INFO_COMMAND_NOT_ALLOWED,
    INFO_CONDITIONS_NOT_SATISFIED,
    INFO_CORRECT_LENGTH,
    INFO_DATA_INVALID,
    INFO_SECURE_MESSAGING_DATA_INCORRECT,
    INFO_FILE_FULL,
    INFO_FILE_INVALID,
    INFO_FILE_NOT_FOUND,
    INFO_FUNCTION_NOT_SUPPORTED,
    INFO_INCORRECT_PARAMETERS_P1P2,
    INFO_INS_NOT_SUPPORTED,
    INFO_RECORD_NOT_FOUND,
    INFO_SECURITY_STATUS_NOT_SATISFIED,
    INFO_UNKNOWN,
    INFO_WRONG_DATA,
    INFO_WRONG_LENGTH,
    INFO_WRONG_PARAMETERS_P1P2;

    public static ReaderConnectionInfoType fromStatusWord(StatusWord statusWord) {
        if (statusWord == StatusWord.NO_ERROR) {
            return INFO_NO_ERROR;
        }
        if (statusWord == StatusWord.APPLET_SELECT_FAILED) {
            return INFO_APPLET_SELECT_FAILED;
        }
        if (statusWord == StatusWord.BYTES_REMAINING) {
            return INFO_BYTES_REMAINING;
        }
        if (statusWord == StatusWord.CLA_NOT_SUPPORTED) {
            return INFO_CLA_NOT_SUPPORTED;
        }
        if (statusWord == StatusWord.COMMAND_NOT_ALLOWED) {
            return INFO_COMMAND_NOT_ALLOWED;
        }
        if (statusWord == StatusWord.CONDITIONS_NOT_SATISFIED) {
            return INFO_CONDITIONS_NOT_SATISFIED;
        }
        if (statusWord == StatusWord.CORRECT_LENGTH) {
            return INFO_CORRECT_LENGTH;
        }
        if (statusWord == StatusWord.DATA_INVALID) {
            return INFO_DATA_INVALID;
        }
        if (statusWord == StatusWord.SECURE_MESSAGING_INCORRECT) {
            return INFO_SECURE_MESSAGING_DATA_INCORRECT;
        }
        if (statusWord == StatusWord.FILE_FULL) {
            return INFO_FILE_FULL;
        }
        if (statusWord == StatusWord.FILE_INVALID) {
            return INFO_FILE_INVALID;
        }
        if (statusWord == StatusWord.FILE_NOT_FOUND) {
            return INFO_FILE_NOT_FOUND;
        }
        if (statusWord == StatusWord.FUNC_NOT_SUPPORTED) {
            return INFO_FUNCTION_NOT_SUPPORTED;
        }
        if (statusWord == StatusWord.INCORRECT_P1P2) {
            return INFO_INCORRECT_PARAMETERS_P1P2;
        }
        if (statusWord == StatusWord.INS_NOT_SUPPORTED) {
            return INFO_INS_NOT_SUPPORTED;
        }
        if (statusWord == StatusWord.RECORD_NOT_FOUND) {
            return INFO_RECORD_NOT_FOUND;
        }
        if (statusWord == StatusWord.SECURITY_STATUS_NOT_SATISFIED) {
            return INFO_SECURITY_STATUS_NOT_SATISFIED;
        }
        if (statusWord == StatusWord.UNKNOWN) {
            return INFO_UNKNOWN;
        }
        if (statusWord == StatusWord.WRONG_DATA) {
            return INFO_WRONG_DATA;
        }
        if (statusWord == StatusWord.WRONG_LENGTH) {
            return INFO_WRONG_LENGTH;
        }
        return statusWord == StatusWord.WRONG_P1P2 ? INFO_WRONG_PARAMETERS_P1P2 : INFO_NO_INFO;
    }
}
