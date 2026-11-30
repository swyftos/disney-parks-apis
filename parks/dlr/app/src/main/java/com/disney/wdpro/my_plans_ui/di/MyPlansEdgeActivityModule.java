package com.disney.wdpro.my_plans_ui.di;

import android.app.Activity;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansFilterActivity;
import java.util.Set;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/di/MyPlansEdgeActivityModule;", "", "<init>", "()V", "provideMyPlansActivities", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansEdgeActivityModule {

    @NotNull
    public static final MyPlansEdgeActivityModule INSTANCE = new MyPlansEdgeActivityModule();

    private MyPlansEdgeActivityModule() {
    }

    @JvmStatic
    @Named("IncludedActivities")
    @NotNull
    public static final Set<Class<? extends Activity>> provideMyPlansActivities() {
        return SetsKt.setOf(MyPlansFilterActivity.class);
    }
}
