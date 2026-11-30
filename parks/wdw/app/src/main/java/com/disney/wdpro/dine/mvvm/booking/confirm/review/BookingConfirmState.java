package com.disney.wdpro.dine.mvvm.booking.confirm.review;

import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "", "<init>", "()V", "InitialLoading", "ProfileLoaded", "ProfileLoadError", "GetAuthLoaded", "GetAuthError", "SubmitOrderLoading", "RetrySubmitOrderLoading", "SubmitOrderFail", "ProcessCardError", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$GetAuthError;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$GetAuthLoaded;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$InitialLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$ProcessCardError;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$ProfileLoadError;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$ProfileLoaded;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$RetrySubmitOrderLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$SubmitOrderFail;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$SubmitOrderLoading;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BookingConfirmState {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$GetAuthError;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "title", "", com.disney.wdpro.android.mdx.views.c.MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GetAuthError extends BookingConfirmState {

        @NotNull
        private final String message;

        @Nullable
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetAuthError(@Nullable String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str2, com.disney.wdpro.android.mdx.views.c.MESSAGE);
            this.title = str;
            this.message = str2;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$GetAuthLoaded;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GetAuthLoaded extends BookingConfirmState {

        @NotNull
        public static final GetAuthLoaded INSTANCE = new GetAuthLoaded();

        private GetAuthLoaded() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$InitialLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InitialLoading extends BookingConfirmState {

        @NotNull
        public static final InitialLoading INSTANCE = new InitialLoading();

        private InitialLoading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$ProcessCardError;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "title", "", com.disney.wdpro.android.mdx.views.c.MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProcessCardError extends BookingConfirmState {

        @NotNull
        private final String message;

        @Nullable
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProcessCardError(@Nullable String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str2, com.disney.wdpro.android.mdx.views.c.MESSAGE);
            this.title = str;
            this.message = str2;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$ProfileLoadError;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "title", "", com.disney.wdpro.android.mdx.views.c.MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProfileLoadError extends BookingConfirmState {

        @NotNull
        private final String message;

        @Nullable
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileLoadError(@Nullable String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str2, com.disney.wdpro.android.mdx.views.c.MESSAGE);
            this.title = str;
            this.message = str2;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$ProfileLoaded;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProfileLoaded extends BookingConfirmState {

        @NotNull
        public static final ProfileLoaded INSTANCE = new ProfileLoaded();

        private ProfileLoaded() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$RetrySubmitOrderLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "loaderRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;)V", "getLoaderRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RetrySubmitOrderLoading extends BookingConfirmState {

        @NotNull
        private final LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RetrySubmitOrderLoading(@NotNull LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel) {
            super(null);
            Intrinsics.checkNotNullParameter(loaderRecyclerModel, "loaderRecyclerModel");
            this.loaderRecyclerModel = loaderRecyclerModel;
        }

        @NotNull
        public final LoaderViewBinder.LoaderRecyclerModel getLoaderRecyclerModel() {
            return this.loaderRecyclerModel;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$SubmitOrderFail;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "title", "", com.disney.wdpro.android.mdx.views.c.MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SubmitOrderFail extends BookingConfirmState {

        @NotNull
        private final String message;

        @Nullable
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubmitOrderFail(@Nullable String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str2, com.disney.wdpro.android.mdx.views.c.MESSAGE);
            this.title = str;
            this.message = str2;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState$SubmitOrderLoading;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmState;", "loaderRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;)V", "getLoaderRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/LoaderViewBinder$LoaderRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SubmitOrderLoading extends BookingConfirmState {

        @NotNull
        private final LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubmitOrderLoading(@NotNull LoaderViewBinder.LoaderRecyclerModel loaderRecyclerModel) {
            super(null);
            Intrinsics.checkNotNullParameter(loaderRecyclerModel, "loaderRecyclerModel");
            this.loaderRecyclerModel = loaderRecyclerModel;
        }

        @NotNull
        public final LoaderViewBinder.LoaderRecyclerModel getLoaderRecyclerModel() {
            return this.loaderRecyclerModel;
        }
    }

    public /* synthetic */ BookingConfirmState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BookingConfirmState() {
    }
}
