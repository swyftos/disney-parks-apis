package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.httpclient.h0;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineServerError;", "Lcom/disney/wdpro/httpclient/h0;", "<init>", "()V", "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineServerError$Error;", "getErrors", "()Ljava/util/List;", "", "getErrorMessage", "()Ljava/lang/String;", "errorMessage", "Ljava/lang/String;", "errors", "Ljava/util/List;", "Error", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineServerError implements h0 {
    public static final int $stable = 8;

    @Nullable
    private final String errorMessage;

    @Nullable
    private final List<Error> errors;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/DineServerError$Error;", "Lcom/disney/wdpro/httpclient/h0$a;", "<init>", "()V", "", "getMessage", "()Ljava/lang/String;", "getTypeId", "getSystemErrorCode", "message", "Ljava/lang/String;", "typeId", "systemErrorCode", "", "missingAffiliations", "Ljava/util/List;", "getMissingAffiliations", "()Ljava/util/List;", "missingAffiliationTitle", "getMissingAffiliationTitle", "missingAffiliationBody", "getMissingAffiliationBody", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Error implements h0.a {
        public static final int $stable = 8;

        @Nullable
        private final String message;

        @Nullable
        private final String missingAffiliationBody;

        @Nullable
        private final String missingAffiliationTitle;

        @Nullable
        private final List<String> missingAffiliations;

        @Nullable
        private final String systemErrorCode;

        @Nullable
        private final String typeId;

        @Nullable
        public String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getMissingAffiliationBody() {
            return this.missingAffiliationBody;
        }

        @Nullable
        public final String getMissingAffiliationTitle() {
            return this.missingAffiliationTitle;
        }

        @Nullable
        public final List<String> getMissingAffiliations() {
            return this.missingAffiliations;
        }

        @Nullable
        public String getSystemErrorCode() {
            return this.systemErrorCode;
        }

        @Nullable
        public String getTypeId() {
            return this.typeId;
        }
    }

    @Nullable
    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public List<Error> getErrors() {
        return this.errors;
    }
}
