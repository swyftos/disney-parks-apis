package com.assaabloy.mobilekeys.api;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public enum MobileKeysApiAdditionalErrorCode {
    PERMISSION_DENIED_FOR_GENERATING_OTP("Permission denied for generating OTP for key"),
    LIST_ADF_FAILED("Failed to list ADF"),
    PERMISSION_DENIED_FOR_READING_ENDPOINT("Permission denied reading endpoint info"),
    GET_LAST_AUTHENTICATION_INFO_FAILED("Failed to get Last Authentication Info"),
    GET_OTP_FAILED("Failed to get OTP"),
    GET_KEYS_FAILED("Failed to get keys"),
    API_SESSION_ACCESS_FAILED("Failed to open Access API session"),
    INVALID_SEOS_SESSION("No valid Seos session"),
    OPEN_READER_SESSION_FAILED("Failed to open Reader session"),
    INVALID_COMMAND_RESULT("Invalid result while processing command"),
    COMMAND_EXECUTE_FAILED("Failed to execute command"),
    INVALID_ENDPOINT_URL("Invalid endpoint URL info"),
    REQUEST_FAILURE("Request failed with status code as in detailed message"),
    CLOSE_SESSION_FAILED("Unable to close session"),
    INVALID_APDU_COMMAND("Invalid APDU command data"),
    LIST_KEYS_FAILED("Failed To List Keys"),
    UPDATE_ENDPOINT_FAILED("Failed to update endpoint"),
    OBTAIN_SEOS_INFO_FAILED("Failed to obtain seos info"),
    INCORRECT_SEOS_INFO("Incorrect Seos info"),
    INVALID_ENDPOINT_INFO("Invalid endpoint info"),
    GET_ENDPOINT_FAILED("Failed to get EndpointInfo"),
    GET_OTP_COUNTER_FAILED("Failed to get OTP Counter"),
    READ_WRAPPING_KEY_FAILED("Failed to read wrapping key fragment from file"),
    LOAD_ESP_FAILED("Failed to load ESP"),
    CREATE_KEY_FAILED("Failed to create new key"),
    REMOVE_FAILED("Failed to remove an item from shared preferences"),
    INVALID_ENVIRONMENT("Invalid environment"),
    ENVIRONMENT_MISMATCH("Environment does not match"),
    API_MIGRATION_REQUIRED("Endpoint API migration required"),
    CIPER_DATA_FAILED("Failed to cipher data"),
    ENCRYPT_DATA_FAILED("Failed to encrypt data"),
    ESP_MIGRATION_FAILED("ESP file system migration failed"),
    WRITE_SHARED_PREFERENCE_FAILED("Unable to write in shared Preferences"),
    ENCRYPT_ALIAS_FAILED("Failed to encrypt data using alias"),
    ENCRYPT_FILESYSTEM_FAILED("Failed to encrypt file system"),
    GENERATING_WRAPPING_KEY_FAILED("Failed to generate math for wrapping key"),
    WRITE_FILE_FAILED("Failed to write file"),
    READ_FRAGMENT_FAILURE("Failed to read fragment from file");

    public final String additionalErrorMessage;

    MobileKeysApiAdditionalErrorCode(String str) {
        this.additionalErrorMessage = str;
    }
}
