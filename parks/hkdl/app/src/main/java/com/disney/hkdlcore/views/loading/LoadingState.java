package com.disney.hkdlcore.views.loading;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/hkdlcore/views/loading/LoadingState;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "FullScreenLoading", "FullScreenLoadingEnableToolbar", "TransparentLoading", "Completed", "Lcom/disney/hkdlcore/views/loading/LoadingState$Completed;", "Lcom/disney/hkdlcore/views/loading/LoadingState$FullScreenLoading;", "Lcom/disney/hkdlcore/views/loading/LoadingState$FullScreenLoadingEnableToolbar;", "Lcom/disney/hkdlcore/views/loading/LoadingState$TransparentLoading;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class LoadingState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/views/loading/LoadingState$Completed;", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Completed extends LoadingState {
        public static final int $stable = 0;
        public static final Completed INSTANCE = new Completed();

        private Completed() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/views/loading/LoadingState$FullScreenLoading;", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class FullScreenLoading extends LoadingState {
        public static final int $stable = 0;
        public static final FullScreenLoading INSTANCE = new FullScreenLoading();

        private FullScreenLoading() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/views/loading/LoadingState$FullScreenLoadingEnableToolbar;", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class FullScreenLoadingEnableToolbar extends LoadingState {
        public static final int $stable = 0;
        public static final FullScreenLoadingEnableToolbar INSTANCE = new FullScreenLoadingEnableToolbar();

        private FullScreenLoadingEnableToolbar() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/views/loading/LoadingState$TransparentLoading;", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class TransparentLoading extends LoadingState {
        public static final int $stable = 0;
        public static final TransparentLoading INSTANCE = new TransparentLoading();

        private TransparentLoading() {
            super(null);
        }
    }

    public /* synthetic */ LoadingState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private LoadingState() {
    }
}
