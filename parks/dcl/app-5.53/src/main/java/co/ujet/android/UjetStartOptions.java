package co.ujet.android;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lco/ujet/android/UjetStartOptions;", "", "builder", "Lco/ujet/android/UjetStartOptions$Builder;", "(Lco/ujet/android/UjetStartOptions$Builder;)V", "isIvrMode", "", "()Z", "isSkipSplash", "ivrPhoneNumber", "", "getIvrPhoneNumber", "()Ljava/lang/String;", "menuKey", "getMenuKey", "preferredChannel", "Lco/ujet/android/UjetPreferredChannel;", "getPreferredChannel", "()Lco/ujet/android/UjetPreferredChannel;", "ticketId", "getTicketId", "unsignedCustomData", "Lco/ujet/android/UjetCustomData;", "getUnsignedCustomData", "()Lco/ujet/android/UjetCustomData;", "Builder", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UjetStartOptions {
    private final boolean isIvrMode;
    private final boolean isSkipSplash;
    private final String ivrPhoneNumber;
    private final String menuKey;
    private final UjetPreferredChannel preferredChannel;
    private final String ticketId;
    private final UjetCustomData unsignedCustomData;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010(\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\rJ\u0010\u0010)\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u0010\u0010+\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\rJ\u0010\u0010,\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006-"}, d2 = {"Lco/ujet/android/UjetStartOptions$Builder;", "", "()V", "isIvrMode", "", "isIvrMode$ujet_basicRelease", "()Z", "setIvrMode$ujet_basicRelease", "(Z)V", "isSkipSplash", "isSkipSplash$ujet_basicRelease", "setSkipSplash$ujet_basicRelease", "ivrPhoneNumber", "", "getIvrPhoneNumber$ujet_basicRelease", "()Ljava/lang/String;", "setIvrPhoneNumber$ujet_basicRelease", "(Ljava/lang/String;)V", "menuKey", "getMenuKey$ujet_basicRelease", "setMenuKey$ujet_basicRelease", "preferredChannel", "Lco/ujet/android/UjetPreferredChannel;", "getPreferredChannel$ujet_basicRelease", "()Lco/ujet/android/UjetPreferredChannel;", "setPreferredChannel$ujet_basicRelease", "(Lco/ujet/android/UjetPreferredChannel;)V", "ticketId", "getTicketId$ujet_basicRelease", "setTicketId$ujet_basicRelease", "unsignedCustomData", "Lco/ujet/android/UjetCustomData;", "getUnsignedCustomData$ujet_basicRelease", "()Lco/ujet/android/UjetCustomData;", "setUnsignedCustomData$ujet_basicRelease", "(Lco/ujet/android/UjetCustomData;)V", "build", "Lco/ujet/android/UjetStartOptions;", "setIvrMode", "setIvrPhoneNumber", "setMenuKey", "setPreferredChannel", "setSkipSplashEnabled", "setTicketId", "setUnsignedCustomData", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private boolean isIvrMode;
        private boolean isSkipSplash;
        private String ivrPhoneNumber;
        private String menuKey;
        private UjetPreferredChannel preferredChannel;
        private String ticketId;
        private UjetCustomData unsignedCustomData;

        public final UjetStartOptions build() {
            return new UjetStartOptions(this, null);
        }

        /* JADX INFO: renamed from: getIvrPhoneNumber$ujet_basicRelease, reason: from getter */
        public final String getIvrPhoneNumber() {
            return this.ivrPhoneNumber;
        }

        /* JADX INFO: renamed from: getMenuKey$ujet_basicRelease, reason: from getter */
        public final String getMenuKey() {
            return this.menuKey;
        }

        /* JADX INFO: renamed from: getPreferredChannel$ujet_basicRelease, reason: from getter */
        public final UjetPreferredChannel getPreferredChannel() {
            return this.preferredChannel;
        }

        /* JADX INFO: renamed from: getTicketId$ujet_basicRelease, reason: from getter */
        public final String getTicketId() {
            return this.ticketId;
        }

        /* JADX INFO: renamed from: getUnsignedCustomData$ujet_basicRelease, reason: from getter */
        public final UjetCustomData getUnsignedCustomData() {
            return this.unsignedCustomData;
        }

        /* JADX INFO: renamed from: isIvrMode$ujet_basicRelease, reason: from getter */
        public final boolean getIsIvrMode() {
            return this.isIvrMode;
        }

        /* JADX INFO: renamed from: isSkipSplash$ujet_basicRelease, reason: from getter */
        public final boolean getIsSkipSplash() {
            return this.isSkipSplash;
        }

        public final Builder setIvrMode(boolean isIvrMode) {
            this.isIvrMode = isIvrMode;
            return this;
        }

        public final void setIvrMode$ujet_basicRelease(boolean z) {
            this.isIvrMode = z;
        }

        public final Builder setIvrPhoneNumber(String ivrPhoneNumber) {
            Intrinsics.checkNotNullParameter(ivrPhoneNumber, "ivrPhoneNumber");
            this.ivrPhoneNumber = ivrPhoneNumber;
            return this;
        }

        public final void setIvrPhoneNumber$ujet_basicRelease(String str) {
            this.ivrPhoneNumber = str;
        }

        public final Builder setMenuKey(String menuKey) {
            this.menuKey = menuKey;
            return this;
        }

        public final void setMenuKey$ujet_basicRelease(String str) {
            this.menuKey = str;
        }

        public final Builder setPreferredChannel(UjetPreferredChannel preferredChannel) {
            this.preferredChannel = preferredChannel;
            return this;
        }

        public final void setPreferredChannel$ujet_basicRelease(UjetPreferredChannel ujetPreferredChannel) {
            this.preferredChannel = ujetPreferredChannel;
        }

        public final void setSkipSplash$ujet_basicRelease(boolean z) {
            this.isSkipSplash = z;
        }

        public final Builder setSkipSplashEnabled(boolean isSkipSplash) {
            this.isSkipSplash = isSkipSplash;
            return this;
        }

        public final Builder setTicketId(String ticketId) {
            this.ticketId = ticketId;
            return this;
        }

        public final void setTicketId$ujet_basicRelease(String str) {
            this.ticketId = str;
        }

        public final Builder setUnsignedCustomData(UjetCustomData unsignedCustomData) {
            this.unsignedCustomData = unsignedCustomData;
            return this;
        }

        public final void setUnsignedCustomData$ujet_basicRelease(UjetCustomData ujetCustomData) {
            this.unsignedCustomData = ujetCustomData;
        }
    }

    private UjetStartOptions(Builder builder) {
        this.menuKey = builder.getMenuKey();
        this.ivrPhoneNumber = builder.getIvrPhoneNumber();
        this.ticketId = builder.getTicketId();
        this.unsignedCustomData = builder.getUnsignedCustomData();
        this.preferredChannel = builder.getPreferredChannel();
        this.isIvrMode = builder.getIsIvrMode();
        this.isSkipSplash = builder.getIsSkipSplash();
    }

    public final String getIvrPhoneNumber() {
        return this.ivrPhoneNumber;
    }

    public final String getMenuKey() {
        return this.menuKey;
    }

    public final UjetPreferredChannel getPreferredChannel() {
        return this.preferredChannel;
    }

    public final String getTicketId() {
        return this.ticketId;
    }

    public final UjetCustomData getUnsignedCustomData() {
        return this.unsignedCustomData;
    }

    /* JADX INFO: renamed from: isIvrMode, reason: from getter */
    public final boolean getIsIvrMode() {
        return this.isIvrMode;
    }

    /* JADX INFO: renamed from: isSkipSplash, reason: from getter */
    public final boolean getIsSkipSplash() {
        return this.isSkipSplash;
    }

    public /* synthetic */ UjetStartOptions(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }
}
