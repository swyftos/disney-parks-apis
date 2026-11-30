package com.disney.wdpro.httpclient.authentication.model;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/ServiceError;", "Ljava/io/Serializable;", "<init>", "()V", "keyCategory", "", "getKeyCategory", "()Ljava/lang/String;", "correlationId", "getCorrelationId", "errors", "", "Lcom/disney/wdpro/httpclient/authentication/model/ServiceError$ErrorEntry;", "getErrors", "()Ljava/util/List;", "getErrorByCode", "code", "getErrorByInputName", "inputName", "ErrorEntry", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServiceError.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceError.kt\ncom/disney/wdpro/httpclient/authentication/model/ServiceError\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n295#2,2:54\n295#2,2:56\n*S KotlinDebug\n*F\n+ 1 ServiceError.kt\ncom/disney/wdpro/httpclient/authentication/model/ServiceError\n*L\n21#1:54,2\n31#1:56,2\n*E\n"})
public final class ServiceError implements Serializable {
    private static final long serialVersionUID = 1;

    @Nullable
    private final String correlationId;

    @NotNull
    private final List<ErrorEntry> errors = CollectionsKt.emptyList();

    @Nullable
    private final String keyCategory;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/ServiceError$ErrorEntry;", "Ljava/io/Serializable;", "<init>", "()V", "code", "", "getCode", "()Ljava/lang/String;", c.CATEGORY, "getCategory", "inputName", "getInputName", "developerMessage", "getDeveloperMessage", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorEntry implements Serializable {
        private static final long serialVersionUID = 1;

        @NotNull
        private final String code = "";

        @NotNull
        private final String category = "";

        @NotNull
        private final String inputName = "";

        @NotNull
        private final String developerMessage = "";

        @NotNull
        public final String getCategory() {
            return this.category;
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final String getDeveloperMessage() {
            return this.developerMessage;
        }

        @NotNull
        public final String getInputName() {
            return this.inputName;
        }
    }

    @Nullable
    public final String getCorrelationId() {
        return this.correlationId;
    }

    @Nullable
    public final ErrorEntry getErrorByCode(@Nullable String code) {
        List<ErrorEntry> list = this.errors;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((ErrorEntry) obj2).getCode(), code)) {
                obj = obj2;
                break;
            }
        }
        return (ErrorEntry) obj;
    }

    @Nullable
    public final ErrorEntry getErrorByInputName(@NotNull String code, @NotNull String inputName) {
        Object next;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        Iterator<T> it = this.errors.iterator();
        while (it.hasNext()) {
            next = it.next();
            ErrorEntry errorEntry = (ErrorEntry) next;
            if (Intrinsics.areEqual(errorEntry.getCode(), code) && Intrinsics.areEqual(errorEntry.getInputName(), inputName)) {
                return (ErrorEntry) next;
            }
        }
        next = null;
        return (ErrorEntry) next;
    }

    @NotNull
    public final List<ErrorEntry> getErrors() {
        return this.errors;
    }

    @Nullable
    public final String getKeyCategory() {
        return this.keyCategory;
    }
}
