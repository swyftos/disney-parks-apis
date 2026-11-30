package com.disney.wdpro.ma.orion.ui.pam;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/MAFlutterActivityIntentFactory;", "", "newIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lcom/disney/wdpro/ma/orion/ui/pam/OrionFlutterActivityConfig;", "isFoundationActivity", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAFlutterActivityIntentFactory {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isFoundationActivity(@NotNull MAFlutterActivityIntentFactory mAFlutterActivityIntentFactory) {
            return MAFlutterActivityIntentFactory.super.isFoundationActivity();
        }
    }

    default boolean isFoundationActivity() {
        return false;
    }

    @NotNull
    Intent newIntent(@NotNull Context context, @NotNull OrionFlutterActivityConfig config);
}
