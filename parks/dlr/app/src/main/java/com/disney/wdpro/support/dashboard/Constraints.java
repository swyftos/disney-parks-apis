package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.service.business.UserApiClientImpl;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Constraints;", "", "authenticated", "", "locale", "Ljava/util/Locale;", "onProperty", "isFromBackground", "<init>", "(ZLjava/util/Locale;ZZ)V", "getAuthenticated", "()Z", "getLocale", "()Ljava/util/Locale;", "getOnProperty", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Builder", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Constraints {
    public static final int $stable = 8;
    private final boolean authenticated;
    private final boolean isFromBackground;

    @NotNull
    private final Locale locale;
    private final boolean onProperty;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Constraints$Builder;", "", "<init>", "()V", "locale", "Ljava/util/Locale;", "authenticated", "", "onProperty", "isFromBackground", "withLocale", "isAuthenticated", "build", "Lcom/disney/wdpro/support/dashboard/Constraints;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCardSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardSource.kt\ncom/disney/wdpro/support/dashboard/Constraints$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
    public static final class Builder {
        public static final int $stable = 8;
        private boolean authenticated;
        private boolean isFromBackground;

        @NotNull
        private Locale locale;
        private boolean onProperty;

        public Builder() {
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, UserApiClientImpl.PARAM_COUNTRY_CODE_VAL);
            this.locale = locale;
        }

        @NotNull
        public final Constraints build() {
            return new Constraints(this.authenticated, this.locale, this.onProperty, this.isFromBackground);
        }

        @NotNull
        public final Builder isAuthenticated(boolean authenticated) {
            this.authenticated = authenticated;
            return this;
        }

        @NotNull
        public final Builder isFromBackground(boolean isFromBackground) {
            this.isFromBackground = isFromBackground;
            return this;
        }

        @NotNull
        public final Builder onProperty(boolean onProperty) {
            this.onProperty = onProperty;
            return this;
        }

        @NotNull
        public final Builder withLocale(@NotNull Locale locale) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            this.locale = locale;
            return this;
        }
    }

    public Constraints() {
        this(false, null, false, false, 15, null);
    }

    public static /* synthetic */ Constraints copy$default(Constraints constraints, boolean z, Locale locale, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = constraints.authenticated;
        }
        if ((i & 2) != 0) {
            locale = constraints.locale;
        }
        if ((i & 4) != 0) {
            z2 = constraints.onProperty;
        }
        if ((i & 8) != 0) {
            z3 = constraints.isFromBackground;
        }
        return constraints.copy(z, locale, z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAuthenticated() {
        return this.authenticated;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Locale getLocale() {
        return this.locale;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getOnProperty() {
        return this.onProperty;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsFromBackground() {
        return this.isFromBackground;
    }

    @NotNull
    public final Constraints copy(boolean authenticated, @NotNull Locale locale, boolean onProperty, boolean isFromBackground) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new Constraints(authenticated, locale, onProperty, isFromBackground);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Constraints)) {
            return false;
        }
        Constraints constraints = (Constraints) other;
        return this.authenticated == constraints.authenticated && Intrinsics.areEqual(this.locale, constraints.locale) && this.onProperty == constraints.onProperty && this.isFromBackground == constraints.isFromBackground;
    }

    public final boolean getAuthenticated() {
        return this.authenticated;
    }

    @NotNull
    public final Locale getLocale() {
        return this.locale;
    }

    public final boolean getOnProperty() {
        return this.onProperty;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.authenticated) * 31) + this.locale.hashCode()) * 31) + Boolean.hashCode(this.onProperty)) * 31) + Boolean.hashCode(this.isFromBackground);
    }

    public final boolean isFromBackground() {
        return this.isFromBackground;
    }

    @NotNull
    public String toString() {
        return "Constraints(authenticated=" + this.authenticated + ", locale=" + this.locale + ", onProperty=" + this.onProperty + ", isFromBackground=" + this.isFromBackground + ")";
    }

    public Constraints(boolean z, @NotNull Locale locale, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.authenticated = z;
        this.locale = locale;
        this.onProperty = z2;
        this.isFromBackground = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Constraints(boolean z, Locale locale, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, UserApiClientImpl.PARAM_COUNTRY_CODE_VAL);
        }
        this(z, locale, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
    }
}
