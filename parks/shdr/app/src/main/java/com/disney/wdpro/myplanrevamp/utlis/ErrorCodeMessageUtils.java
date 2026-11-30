package com.disney.wdpro.myplanrevamp.utlis;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/ErrorCodeMessageUtils;", "", "<init>", "()V", "MYPLAN_SUCCESS_CODE", "", "MYPLAN_HISTORY_PLAN_CODE", "EDIT_PLAN_NAME_INVALID_CHARACTERS_CODE", "EDIT_PLAN_NAME_LENGTH_LIMIT_CODE", "EDIT_PLAN_NAME_SENSITIVE_WORDS_CODE", "UPDATE_DATE_FAILED_CODE", "CHANGE_DATE_MAXIMUM_LIMIT", "DELETE_PLAN_PLAN_NOT_EXIST_CODE", "DELETE_PLAN_PLAN_OVER_CODE", "PLAN_DATE_CANNOT_BEFORE_CURRENT_DAY_CODE", "PLAN_MERGE_EXCEED_MAX_LIMIT_CODE", "DELETE_PLAN_PLAN_NO_ACCESS_ALLOWED_CODE", "COPY_TEMPLATE_PLAN_EXCEED_MAX_LIMIT_CODE", "COPY_TEMPLATE_PLAN_FAILED_CODE", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ErrorCodeMessageUtils {
    public static final String CHANGE_DATE_MAXIMUM_LIMIT = "0602B0011";
    public static final String COPY_TEMPLATE_PLAN_EXCEED_MAX_LIMIT_CODE = "0602B0041";
    public static final String COPY_TEMPLATE_PLAN_FAILED_CODE = "0602B0040";
    public static final String DELETE_PLAN_PLAN_NOT_EXIST_CODE = "0602B0005";
    public static final String DELETE_PLAN_PLAN_NO_ACCESS_ALLOWED_CODE = "0601A0013";
    public static final String DELETE_PLAN_PLAN_OVER_CODE = "0602B0003";
    public static final String EDIT_PLAN_NAME_INVALID_CHARACTERS_CODE = "0602B0010";
    public static final String EDIT_PLAN_NAME_LENGTH_LIMIT_CODE = "0602B0015";
    public static final String EDIT_PLAN_NAME_SENSITIVE_WORDS_CODE = "0602B0016";
    public static final ErrorCodeMessageUtils INSTANCE = new ErrorCodeMessageUtils();
    public static final String MYPLAN_HISTORY_PLAN_CODE = "0602B0003";
    public static final String MYPLAN_SUCCESS_CODE = "0";
    public static final String PLAN_DATE_CANNOT_BEFORE_CURRENT_DAY_CODE = "0601A0020";
    public static final String PLAN_MERGE_EXCEED_MAX_LIMIT_CODE = "0602B0021";
    public static final String UPDATE_DATE_FAILED_CODE = "0602B0014";

    private ErrorCodeMessageUtils() {
    }
}
