package com.disney.hkdlprofile.network;

import com.disney.hkdlcore.data.datasource.entity.CustomError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlprofile/network/ApiStatus;", "T", "", "<init>", "()V", "Success", "Error", "Loading", "Lcom/disney/hkdlprofile/network/ApiStatus$Error;", "Lcom/disney/hkdlprofile/network/ApiStatus$Loading;", "Lcom/disney/hkdlprofile/network/ApiStatus$Success;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ApiStatus<T> {

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/hkdlprofile/network/ApiStatus$Error;", "Lcom/disney/hkdlprofile/network/ApiStatus;", "", "message", "", "error", "Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "<init>", "(Ljava/lang/String;Lcom/disney/hkdlcore/data/datasource/entity/CustomError;)V", "getMessage", "()Ljava/lang/String;", "getError", "()Lcom/disney/hkdlcore/data/datasource/entity/CustomError;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Error extends ApiStatus {
        private final CustomError error;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String str, CustomError customError) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
            this.error = customError;
        }

        public final CustomError getError() {
            return this.error;
        }

        public final String getMessage() {
            return this.message;
        }

        public /* synthetic */ Error(String str, CustomError customError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : customError);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/hkdlprofile/network/ApiStatus$Loading;", "Lcom/disney/hkdlprofile/network/ApiStatus;", "", "<init>", "()V", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Loading extends ApiStatus {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/hkdlprofile/network/ApiStatus$Success;", "T", "Lcom/disney/hkdlprofile/network/ApiStatus;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Success<T> extends ApiStatus<T> {
        private final T data;

        public Success(T t) {
            super(null);
            this.data = t;
        }

        public final T getData() {
            return this.data;
        }
    }

    public /* synthetic */ ApiStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ApiStatus() {
    }
}
