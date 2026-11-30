package com.disney.hkdlcore.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.views.bases.AnimatedNavHostFragment;
import com.disney.hkdlcore.views.bases.BaseNavHostActivity;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import com.disney.hkdlcore.views.scanner.ScannerTicketActivity;
import com.disney.hkdlcore.views.selfie.SelfieActivity;
import com.disney.hkdlcore.views.textIconList.TextIconListFragment;
import com.disney.hkdlcore.views.textInstruction.TextInstructionFragment;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'¨\u0006\u0012"}, d2 = {"Lcom/disney/hkdlcore/di/CoreActivityBuilderModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "contributesSelfieActivity", "Lcom/disney/hkdlcore/views/selfie/SelfieActivity;", "contributesScannerTicketActivity", "Lcom/disney/hkdlcore/views/scanner/ScannerTicketActivity;", "contributesMaintenanceActivity", "Lcom/disney/hkdlcore/views/maintenance/MaintenanceActivity;", "contributesBaseNavHostActivity", "Lcom/disney/hkdlcore/views/bases/BaseNavHostActivity;", "contributesTextInstructionFragment", "Lcom/disney/hkdlcore/views/textInstruction/TextInstructionFragment;", "contributesAnimatedNavHostFragment", "Lcom/disney/hkdlcore/views/bases/AnimatedNavHostFragment;", "contributesTextIconListFragment", "Lcom/disney/hkdlcore/views/textIconList/TextIconListFragment;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class CoreActivityBuilderModule {
    public static final int $stable = 0;

    public abstract AnimatedNavHostFragment contributesAnimatedNavHostFragment();

    public abstract BaseNavHostActivity contributesBaseNavHostActivity();

    public abstract MaintenanceActivity contributesMaintenanceActivity();

    public abstract ScannerTicketActivity contributesScannerTicketActivity();

    public abstract SelfieActivity contributesSelfieActivity();

    public abstract TextIconListFragment contributesTextIconListFragment();

    public abstract TextInstructionFragment contributesTextInstructionFragment();
}
