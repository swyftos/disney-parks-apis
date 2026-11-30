package com.disney.wdpro.opp.dine.mvvm.core.error;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B=\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onDismiss", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onRetry", "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "withRetry", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Z)V", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "getOnRetry", "getMessage", "()Ljava/lang/String;", "getTitle", "getWithRetry", "()Z", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderErrorBannerBuilder {
    public static final int $stable = 0;

    @NotNull
    private final String message;

    @NotNull
    private final Function0<Unit> onDismiss;

    @NotNull
    private final Function0<Unit> onRetry;

    @NotNull
    private final String title;
    private final boolean withRetry;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0014\u0010\u0007\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0014\u0010\n\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "onDismiss", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onRetry", "build", "Lcom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMobileOrderErrorBannerBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderErrorBannerBuilder.kt\ncom/disney/wdpro/opp/dine/mvvm/core/error/MobileOrderErrorBannerBuilder$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private Function0<Unit> onRetry;

        @NotNull
        private String message = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;

        @NotNull
        private String title = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;

        @NotNull
        private Function0<Unit> onDismiss = new Function0() { // from class: p30.b
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };

        @NotNull
        public final MobileOrderErrorBannerBuilder build() {
            Function0<Unit> function0 = this.onDismiss;
            Function0<Unit> function1 = this.onRetry;
            if (function1 == null) {
                function1 = new Function0() { // from class: p30.a
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
            }
            return new MobileOrderErrorBannerBuilder(function0, function1, this.message, this.title, this.onRetry != null, null);
        }

        @NotNull
        public final Builder message(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            return this;
        }

        @NotNull
        public final Builder onDismiss(@NotNull Function0<Unit> onDismiss) {
            Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
            this.onDismiss = onDismiss;
            return this;
        }

        @NotNull
        public final Builder onRetry(@NotNull Function0<Unit> onRetry) {
            Intrinsics.checkNotNullParameter(onRetry, "onRetry");
            this.onRetry = onRetry;
            return this;
        }

        @NotNull
        public final Builder title(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            return this;
        }
    }

    public /* synthetic */ MobileOrderErrorBannerBuilder(Function0 function0, Function0 function1, String str, String str2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, str, str2, z);
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    @NotNull
    public final Function0<Unit> getOnRetry() {
        return this.onRetry;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final boolean getWithRetry() {
        return this.withRetry;
    }

    private MobileOrderErrorBannerBuilder(Function0<Unit> function0, Function0<Unit> function1, String str, String str2, boolean z) {
        this.onDismiss = function0;
        this.onRetry = function1;
        this.message = str;
        this.title = str2;
        this.withRetry = z;
    }
}
