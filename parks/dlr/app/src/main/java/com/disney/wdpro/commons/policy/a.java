package com.disney.wdpro.commons.policy;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u0000 \f2\u00020\u0001:\u0003\n\b\u0003J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commons/policy/a;", "", "Lcom/disney/wdpro/commons/policy/a$a;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/commons/policy/a$b;", "d", "", "b", "()Ljava/lang/String;", "a", "()Lcom/disney/wdpro/commons/policy/a$a;", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String KEY_MIN_AGE_BAND = "minAgeBandToBlockApp";

    @NotNull
    public static final String KEY_MIN_VERSION = "minAppVersionForPlayAgeSignals";

    @NotNull
    public static final String MESSAGE_BLOCK_SCREEN = "genericBlockScreenAndroid";

    @NotNull
    public static final String MESSAGE_UNKNOWN_ERROR = "unknownErrorAndroid";

    @NotNull
    public static final String PREF_FAKE_AGE_ERROR_CODE = "age_gating_fake_error_code";

    @NotNull
    public static final String PREF_FAKE_AGE_LOWER = "age_gating_fake_age_lower";

    @NotNull
    public static final String PREF_FAKE_AGE_SIGNALS_ENABLED = "age_gating_fake_enabled";

    @NotNull
    public static final String PREF_FAKE_AGE_SIGNALS_STATUS = "age_gating_fake_status";

    @NotNull
    public static final String PREF_FAKE_AGE_UPPER = "age_gating_fake_age_upper";

    /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$a;", "", "<init>", "()V", "g", "e", "a", "b", "f", "c", "d", "Lcom/disney/wdpro/commons/policy/a$a$a;", "Lcom/disney/wdpro/commons/policy/a$a$b;", "Lcom/disney/wdpro/commons/policy/a$a$c;", "Lcom/disney/wdpro/commons/policy/a$a$d;", "Lcom/disney/wdpro/commons/policy/a$a$e;", "Lcom/disney/wdpro/commons/policy/a$a$f;", "Lcom/disney/wdpro/commons/policy/a$a$g;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0018a {

        /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.a$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$a$a;", "Lcom/disney/wdpro/commons/policy/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class C0019a extends AbstractC0018a {

            @NotNull
            public static final C0019a INSTANCE = new C0019a();

            private C0019a() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C0019a);
            }

            public int hashCode() {
                return -563858949;
            }

            @NotNull
            public String toString() {
                return "ApprovalDenied";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.a$a$b */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$a$b;", "Lcom/disney/wdpro/commons/policy/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class b extends AbstractC0018a {

            @NotNull
            public static final b INSTANCE = new b();

            private b() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1760206647;
            }

            @NotNull
            public String toString() {
                return "ApprovalPending";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.a$a$c, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$a$c;", "Lcom/disney/wdpro/commons/policy/a$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends AbstractC0018a {

            @Nullable
            private final Exception exception;

            public Error(@Nullable Exception exc) {
                super(null);
                this.exception = exc;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.exception, ((Error) other).exception);
            }

            public int hashCode() {
                Exception exc = this.exception;
                if (exc == null) {
                    return 0;
                }
                return exc.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(exception=" + this.exception + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.a$a$d */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$a$d;", "Lcom/disney/wdpro/commons/policy/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class d extends AbstractC0018a {

            @NotNull
            public static final d INSTANCE = new d();

            private d() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return -1324260711;
            }

            @NotNull
            public String toString() {
                return "NotInScope";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.a$a$e, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$a$e;", "Lcom/disney/wdpro/commons/policy/a$a;", "", "lowerBound", "upperBound", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "b", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SharedAge extends AbstractC0018a {

            @Nullable
            private final Integer lowerBound;

            @Nullable
            private final Integer upperBound;

            public SharedAge(@Nullable Integer num, @Nullable Integer num2) {
                super(null);
                this.lowerBound = num;
                this.upperBound = num2;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final Integer getLowerBound() {
                return this.lowerBound;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final Integer getUpperBound() {
                return this.upperBound;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SharedAge)) {
                    return false;
                }
                SharedAge sharedAge = (SharedAge) other;
                return Intrinsics.areEqual(this.lowerBound, sharedAge.lowerBound) && Intrinsics.areEqual(this.upperBound, sharedAge.upperBound);
            }

            public int hashCode() {
                Integer num = this.lowerBound;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                Integer num2 = this.upperBound;
                return iHashCode + (num2 != null ? num2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "SharedAge(lowerBound=" + this.lowerBound + ", upperBound=" + this.upperBound + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.a$a$f */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$a$f;", "Lcom/disney/wdpro/commons/policy/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class f extends AbstractC0018a {

            @NotNull
            public static final f INSTANCE = new f();

            private f() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof f);
            }

            public int hashCode() {
                return 1960682669;
            }

            @NotNull
            public String toString() {
                return "Unknown";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.a$a$g */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$a$g;", "Lcom/disney/wdpro/commons/policy/a$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class g extends AbstractC0018a {

            @NotNull
            public static final g INSTANCE = new g();

            private g() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof g);
            }

            public int hashCode() {
                return -1102630203;
            }

            @NotNull
            public String toString() {
                return "Verified";
            }
        }

        public /* synthetic */ AbstractC0018a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0018a() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "ALLOWED", "UNDERAGE", "APPROVAL_DENIED", "APPROVAL_PENDING", "ERROR", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        ALLOWED,
        UNDERAGE,
        APPROVAL_DENIED,
        APPROVAL_PENDING,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.policy.a$c, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commons/policy/a$c;", "", "<init>", "()V", "", "KEY_MIN_VERSION", "Ljava/lang/String;", "KEY_MIN_AGE_BAND", "MESSAGE_BLOCK_SCREEN", "MESSAGE_UNKNOWN_ERROR", "PREF_FAKE_AGE_SIGNALS_ENABLED", "PREF_FAKE_AGE_SIGNALS_STATUS", "PREF_FAKE_AGE_LOWER", "PREF_FAKE_AGE_UPPER", "PREF_FAKE_AGE_ERROR_CODE", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String KEY_MIN_AGE_BAND = "minAgeBandToBlockApp";

        @NotNull
        public static final String KEY_MIN_VERSION = "minAppVersionForPlayAgeSignals";

        @NotNull
        public static final String MESSAGE_BLOCK_SCREEN = "genericBlockScreenAndroid";

        @NotNull
        public static final String MESSAGE_UNKNOWN_ERROR = "unknownErrorAndroid";

        @NotNull
        public static final String PREF_FAKE_AGE_ERROR_CODE = "age_gating_fake_error_code";

        @NotNull
        public static final String PREF_FAKE_AGE_LOWER = "age_gating_fake_age_lower";

        @NotNull
        public static final String PREF_FAKE_AGE_SIGNALS_ENABLED = "age_gating_fake_enabled";

        @NotNull
        public static final String PREF_FAKE_AGE_SIGNALS_STATUS = "age_gating_fake_status";

        @NotNull
        public static final String PREF_FAKE_AGE_UPPER = "age_gating_fake_age_upper";

        private Companion() {
        }
    }

    @Nullable
    default AbstractC0018a a() {
        return null;
    }

    @Nullable
    String b();

    @Nullable
    Object c(@NotNull Continuation<? super AbstractC0018a> continuation);

    @Nullable
    Object d(@NotNull Continuation<? super b> continuation);
}
