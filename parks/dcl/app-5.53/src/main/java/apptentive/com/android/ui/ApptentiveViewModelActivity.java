package apptentive.com.android.ui;

import android.os.Bundle;
import kotlin.Metadata;

/* JADX INFO: compiled from: ApptentiveViewModelActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0015¨\u0006\b"}, d2 = {"Lapptentive/com/android/ui/ApptentiveViewModelActivity;", "Lapptentive/com/android/ui/ApptentiveActivity;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class ApptentiveViewModelActivity extends ApptentiveActivity {
    public static final String EXTRA_LOCAL_DARK_MODE = "apptentive.intent.extra.EXTRA_LOCAL_DARK_MODE";

    /* JADX WARN: Multi-variable type inference failed */
    @Override // apptentive.com.android.ui.ApptentiveActivity
    protected void onCreate(Bundle savedInstanceState) {
        getDelegate().setLocalNightMode(getIntent().getIntExtra(EXTRA_LOCAL_DARK_MODE, -100));
        super.onCreate(savedInstanceState);
    }
}
