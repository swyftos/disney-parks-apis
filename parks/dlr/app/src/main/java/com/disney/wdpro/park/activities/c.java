package com.disney.wdpro.park.activities;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t30.CustomHeader;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/park/activities/c;", "", "<init>", "()V", "b", "a", "Lcom/disney/wdpro/park/activities/c$a;", "Lcom/disney/wdpro/park/activities/c$b;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class c {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/park/activities/c$a;", "Lcom/disney/wdpro/park/activities/c;", "<init>", "()V", "a", "b", "Lcom/disney/wdpro/park/activities/c$a$a;", "Lcom/disney/wdpro/park/activities/c$a$b;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a extends c {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.park.activities.c$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/park/activities/c$a$a;", "Lcom/disney/wdpro/park/activities/c$a;", "<init>", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0000a extends a {
            public static final int $stable = 0;

            @NotNull
            public static final C0000a INSTANCE = new C0000a();

            private C0000a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.activities.c$a$b, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/activities/c$a$b;", "Lcom/disney/wdpro/park/activities/c$a;", "Lt30/a;", "newCustomHeader", "<init>", "(Lt30/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lt30/a;", "a", "()Lt30/a;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Success extends a {
            public static final int $stable = 0;

            @NotNull
            private final CustomHeader newCustomHeader;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull CustomHeader customHeader) {
                super(null);
                Intrinsics.checkNotNullParameter(customHeader, "newCustomHeader");
                this.newCustomHeader = customHeader;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final CustomHeader getNewCustomHeader() {
                return this.newCustomHeader;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.newCustomHeader, ((Success) other).newCustomHeader);
            }

            public int hashCode() {
                return this.newCustomHeader.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(newCustomHeader=" + this.newCustomHeader + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/park/activities/c$b;", "Lcom/disney/wdpro/park/activities/c;", "<init>", "()V", "a", "b", "Lcom/disney/wdpro/park/activities/c$b$a;", "Lcom/disney/wdpro/park/activities/c$b$b;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b extends c {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/park/activities/c$b$a;", "Lcom/disney/wdpro/park/activities/c$b;", "<init>", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {
            public static final int $stable = 0;

            @NotNull
            public static final a INSTANCE = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.activities.c$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/park/activities/c$b$b;", "Lcom/disney/wdpro/park/activities/c$b;", "<init>", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0001b extends b {
            public static final int $stable = 0;

            @NotNull
            public static final C0001b INSTANCE = new C0001b();

            private C0001b() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
            super(null);
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private c() {
    }
}
