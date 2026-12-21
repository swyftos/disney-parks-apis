package com.disney.wdpro.commons.screenreporter;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Optional;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenReporterLifecycleObserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/screenreporter/ScreenReporterLifecycleObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "screenReporter", "Ljava/util/Optional;", "Lcom/disney/wdpro/commons/screenreporter/ScreenReporter;", "(Ljava/util/Optional;)V", "onResume", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "reportScreen", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ScreenReporterLifecycleObserver implements DefaultLifecycleObserver {
    private final Optional<ScreenReporter> screenReporter;

    @Inject
    public ScreenReporterLifecycleObserver(Optional<ScreenReporter> optional) {
        Intrinsics.checkNotNullParameter(optional, "screenReporter");
        this.screenReporter = optional;
    }

    public void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        reportScreen(owner);
    }

    private final void reportScreen(LifecycleOwner owner) {
        ScreenReportingData screenReportingData = owner instanceof ScreenReportingData ? (ScreenReportingData) owner : null;
        if (screenReportingData != null && this.screenReporter.isPresent() && screenReportingData.isScreenNameAutoSent()) {
            this.screenReporter.get().sendScreenName(screenReportingData.getScreenKey(), screenReportingData.getDynamicScreenKey(), screenReportingData.getDynamicScreenId());
        }
    }
}
