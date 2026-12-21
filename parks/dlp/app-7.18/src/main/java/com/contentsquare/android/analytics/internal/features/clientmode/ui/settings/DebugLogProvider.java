package com.contentsquare.android.analytics.internal.features.clientmode.ui.settings;

import androidx.core.content.FileProvider;
import com.contentsquare.android.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/contentsquare/android/analytics/internal/features/clientmode/ui/settings/DebugLogProvider;", "Landroidx/core/content/FileProvider;", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DebugLogProvider extends FileProvider {
    public DebugLogProvider() {
        super(R.xml.contentsquare_provider_logs);
    }
}
