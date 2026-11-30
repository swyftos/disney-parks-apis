package com.disney.wdpro.httpclient.authentication.model;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0002\b\u0005J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/f;", "Ljava/io/Serializable;", "", "code", "Lcom/disney/wdpro/httpclient/authentication/model/f$b;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/f$b;", "inputName", "b", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/authentication/model/f$b;", "keyCategory", "Ljava/lang/String;", "getKeyCategory", "()Ljava/lang/String;", "correlationId", "getCorrelationId", "", "errors", "Ljava/util/List;", "c", "()Ljava/util/List;", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServiceError.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceError.kt\ncom/disney/wdpro/httpclient/authentication/model/ServiceError\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n295#2,2:54\n295#2,2:56\n*S KotlinDebug\n*F\n+ 1 ServiceError.kt\ncom/disney/wdpro/httpclient/authentication/model/ServiceError\n*L\n21#1:54,2\n31#1:56,2\n*E\n"})
public final class f implements Serializable {
    private static final long serialVersionUID = 1;

    @Nullable
    private final String correlationId;

    @NotNull
    private final List<b> errors;

    @Nullable
    private final String keyCategory;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/httpclient/authentication/model/f$b;", "Ljava/io/Serializable;", "<init>", "()V", "", "code", "Ljava/lang/String;", "a", "()Ljava/lang/String;", hy.c.CATEGORY, "getCategory", "inputName", "b", "developerMessage", "getDeveloperMessage", "Companion", "oauth-http-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Serializable {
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
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getInputName() {
            return this.inputName;
        }
    }

    @Nullable
    public final b a(@Nullable String code) {
        List<b> list = this.errors;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((b) obj2).getCode(), code)) {
                obj = obj2;
                break;
            }
        }
        return (b) obj;
    }

    @Nullable
    public final b b(@NotNull String code, @NotNull String inputName) {
        Object next;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        Iterator<T> it = this.errors.iterator();
        while (it.hasNext()) {
            next = it.next();
            b bVar = (b) next;
            if (Intrinsics.areEqual(bVar.getCode(), code) && Intrinsics.areEqual(bVar.getInputName(), inputName)) {
                return (b) next;
            }
        }
        next = null;
        return (b) next;
    }

    @NotNull
    public final List<b> c() {
        return this.errors;
    }
}
