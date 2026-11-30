package com.disney.hkdlcore.viewmodels;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/ScannerCameraState;", C4Constants.LogDomain.DEFAULT, "ScannerCameraViewDisabledState", "ScannerCameraViewPermissionDeniedState", "ScannerCameraViewStart", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraState$ScannerCameraViewDisabledState;", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraState$ScannerCameraViewPermissionDeniedState;", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraState$ScannerCameraViewStart;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ScannerCameraState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/ScannerCameraState$ScannerCameraViewDisabledState;", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraState;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ScannerCameraViewDisabledState implements ScannerCameraState {
        public static final int $stable = 0;
        public static final ScannerCameraViewDisabledState INSTANCE = new ScannerCameraViewDisabledState();

        private ScannerCameraViewDisabledState() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/ScannerCameraState$ScannerCameraViewPermissionDeniedState;", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraState;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ScannerCameraViewPermissionDeniedState implements ScannerCameraState {
        public static final int $stable = 0;
        public static final ScannerCameraViewPermissionDeniedState INSTANCE = new ScannerCameraViewPermissionDeniedState();

        private ScannerCameraViewPermissionDeniedState() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/ScannerCameraState$ScannerCameraViewStart;", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraState;", "<init>", "()V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ScannerCameraViewStart implements ScannerCameraState {
        public static final int $stable = 0;
        public static final ScannerCameraViewStart INSTANCE = new ScannerCameraViewStart();

        private ScannerCameraViewStart() {
        }
    }
}
