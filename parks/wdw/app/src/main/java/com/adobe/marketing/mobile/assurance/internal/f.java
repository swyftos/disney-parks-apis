package com.adobe.marketing.mobile.assurance.internal;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\nR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/f;", "", "", "errorResId", "descriptionResId", "", "isRetryable", "<init>", "(Ljava/lang/String;IIIZ)V", "I", "Z", "", "getError", "()Ljava/lang/String;", "error", "getDescription", "description", "GENERIC_ERROR", "NO_ORG_ID", "ORG_ID_MISMATCH", "CONNECTION_LIMIT", "EVENT_LIMIT", "CLIENT_ERROR", "SESSION_DELETED", "CREATE_DEVICE_REQUEST_MALFORMED", "STATUS_CHECK_REQUEST_MALFORMED", "RETRY_LIMIT_REACHED", "CREATE_DEVICE_REQUEST_FAILED", "DEVICE_STATUS_REQUEST_FAILED", "UNEXPECTED_ERROR", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum f {
    GENERIC_ERROR(hc.b.error_title_incorrect_pin_or_network, hc.b.error_desc_incorrect_pin_or_network, true),
    NO_ORG_ID(hc.b.error_title_invalid_org_id, hc.b.error_desc_invalid_org_id, false),
    ORG_ID_MISMATCH(hc.b.error_title_unauthorized_access, hc.b.error_desc_unauthorized_access, false),
    CONNECTION_LIMIT(hc.b.error_title_connection_limit, hc.b.error_desc_connection_limit, false),
    EVENT_LIMIT(hc.b.error_title_event_limit, hc.b.error_desc_event_limit, false),
    CLIENT_ERROR(hc.b.error_title_unexpected_error, hc.b.error_desc_unexpected_error, false),
    SESSION_DELETED(hc.b.error_title_session_deleted, hc.b.error_desc_session_deleted, false),
    CREATE_DEVICE_REQUEST_MALFORMED(hc.b.error_title_invalid_registration_request, hc.b.error_desc_invalid_registration_request, false),
    STATUS_CHECK_REQUEST_MALFORMED(hc.b.error_title_invalid_registration_request, hc.b.error_desc_invalid_registration_request, false),
    RETRY_LIMIT_REACHED(hc.b.error_title_retry_limit_reached, hc.b.error_desc_retry_limit_reached, true),
    CREATE_DEVICE_REQUEST_FAILED(hc.b.error_title_registration_error, hc.b.error_desc_registration_error, true),
    DEVICE_STATUS_REQUEST_FAILED(hc.b.error_title_registration_error, hc.b.error_desc_registration_error, true),
    UNEXPECTED_ERROR(hc.b.error_title_invalid_registration_response, hc.b.error_desc_invalid_registration_response, true);

    private final int descriptionResId;
    private final int errorResId;

    @JvmField
    public final boolean isRetryable;

    f(int i, int i2, boolean z) {
        this.errorResId = i;
        this.descriptionResId = i2;
        this.isRetryable = z;
    }

    @NotNull
    public final String getDescription() {
        Context applicationContext = ld.k0.f().a().getApplicationContext();
        String string = applicationContext != null ? applicationContext.getString(this.descriptionResId) : null;
        return string == null ? "" : string;
    }

    @NotNull
    public final String getError() {
        Context applicationContext = ld.k0.f().a().getApplicationContext();
        String string = applicationContext != null ? applicationContext.getString(this.errorResId) : null;
        return string == null ? "" : string;
    }
}
