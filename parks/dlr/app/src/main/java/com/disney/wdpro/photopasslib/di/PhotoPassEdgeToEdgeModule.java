package com.disney.wdpro.photopasslib.di;

import android.app.Activity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewActivity;
import java.util.Set;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/di/PhotoPassEdgeToEdgeModule;", "", "<init>", "()V", "provideEdgeToEdgeExcludedActivities", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassEdgeToEdgeModule {
    public static final int $stable = 0;

    @NotNull
    public static final PhotoPassEdgeToEdgeModule INSTANCE = new PhotoPassEdgeToEdgeModule();

    private PhotoPassEdgeToEdgeModule() {
    }

    @JvmStatic
    @Named("ExcludedActivities")
    @NotNull
    public static final Set<Class<? extends Activity>> provideEdgeToEdgeExcludedActivities() {
        return SetsKt.setOf(new Class[]{ARPlusLensActivity.class, ARPlusLensPreviewActivity.class});
    }
}
