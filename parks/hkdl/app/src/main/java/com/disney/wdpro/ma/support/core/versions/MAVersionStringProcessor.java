package com.disney.wdpro.ma.support.core.versions;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor;", MMEConstants.EMPTY, "compareWith", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult;", MMEConstants.EMPTY, "other", "MAVersionStringResult", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface MAVersionStringProcessor {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static MAVersionStringResult compareWith(MAVersionStringProcessor mAVersionStringProcessor, String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "$receiver");
            Intrinsics.checkNotNullParameter(str2, "other");
            return MAVersionStringProcessor.super.compareWith(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult;", MMEConstants.EMPTY, "<init>", "()V", "isEqualOrGreater", MMEConstants.EMPTY, "Greater", "Equal", "Less", "Failure", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult$Equal;", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult$Failure;", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult$Greater;", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult$Less;", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static abstract class MAVersionStringResult {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult$Equal;", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult;", "<init>", "()V", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Equal extends MAVersionStringResult {
            public static final Equal INSTANCE = new Equal();

            private Equal() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult$Failure;", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getE", "()Ljava/lang/Exception;", "component1", "copy", "equals", MMEConstants.EMPTY, "other", MMEConstants.EMPTY, "hashCode", MMEConstants.EMPTY, "toString", MMEConstants.EMPTY, "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final /* data */ class Failure extends MAVersionStringResult {
            private final Exception e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(Exception exc) {
                super(null);
                Intrinsics.checkNotNullParameter(exc, "e");
                this.e = exc;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, Exception exc, int i, Object obj) {
                if ((i & 1) != 0) {
                    exc = failure.e;
                }
                return failure.copy(exc);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Exception getE() {
                return this.e;
            }

            public final Failure copy(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return new Failure(e);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.areEqual(this.e, ((Failure) other).e);
            }

            public final Exception getE() {
                return this.e;
            }

            public int hashCode() {
                return this.e.hashCode();
            }

            public String toString() {
                return "Failure(e=" + this.e + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult$Greater;", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult;", "<init>", "()V", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Greater extends MAVersionStringResult {
            public static final Greater INSTANCE = new Greater();

            private Greater() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult$Less;", "Lcom/disney/wdpro/ma/support/core/versions/MAVersionStringProcessor$MAVersionStringResult;", "<init>", "()V", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
        public static final class Less extends MAVersionStringResult {
            public static final Less INSTANCE = new Less();

            private Less() {
                super(null);
            }
        }

        public /* synthetic */ MAVersionStringResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isEqualOrGreater() {
            return Intrinsics.areEqual(this, Greater.INSTANCE) || Intrinsics.areEqual(this, Equal.INSTANCE);
        }

        private MAVersionStringResult() {
        }
    }

    default MAVersionStringResult compareWith(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "other");
        try {
            int iCompare = new MAVersionStringComparator().compare(str, str2);
            if (iCompare != -1) {
                return iCompare != 1 ? MAVersionStringResult.Equal.INSTANCE : MAVersionStringResult.Greater.INSTANCE;
            }
            return MAVersionStringResult.Less.INSTANCE;
        } catch (Exception e) {
            return new MAVersionStringResult.Failure(e);
        }
    }
}
