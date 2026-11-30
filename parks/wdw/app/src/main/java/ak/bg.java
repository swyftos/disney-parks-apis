package ak;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nPathGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathGenerator.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/PathGenerator\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,96:1\n29#2:97\n*S KotlinDebug\n*F\n+ 1 PathGenerator.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/PathGenerator\n*L\n29#1:97\n*E\n"})
public final class bg {

    @NotNull
    public final Application a;

    @NotNull
    public final u2 b;

    @NotNull
    public final cj.c c;

    public bg(@NotNull Application application, @NotNull u2 u2Var) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(u2Var, "viewUtil");
        this.a = application;
        this.b = u2Var;
        this.c = new cj.c("PathGenerator");
    }

    @NotNull
    public final String a(@Nullable Activity activity, @NotNull String str) {
        String strReplace$default;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(str, "pageTitle");
        Uri uri = Uri.parse("app-and://" + this.a.getPackageName());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        if (activity == null || (strReplace$default = StringsKt.replace$default(activity.getClass().getSimpleName(), "Activity", ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null)) == null) {
            strReplace$default = "WebView";
        }
        ViewGroup viewGroup2 = activity != null ? (ViewGroup) activity.findViewById(R.id.content) : null;
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendPath(strReplace$default);
        if (viewGroup2 != null) {
            u2 u2Var = this.b;
            u2Var.getClass();
            Intrinsics.checkNotNullParameter(viewGroup2, "root");
            ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
            arrayBlockingQueue.add(viewGroup2);
            u2Var.a.f("Finding the biggest segment in " + viewGroup2);
            loop0: while (true) {
                viewGroup = null;
                while (true) {
                    if (viewGroup != null || arrayBlockingQueue.isEmpty()) {
                        break loop0;
                    }
                    Object objPoll = arrayBlockingQueue.poll();
                    Intrinsics.checkNotNull(objPoll);
                    viewGroup = (ViewGroup) objPoll;
                    View viewB = u2Var.b(viewGroup);
                    if (viewB == null) {
                        u2Var.a.f("No biggest child, returning: " + viewGroup);
                    } else {
                        if (viewB instanceof AdapterView) {
                            u2Var.a.f("Found an AdapterView, returning as biggest: " + viewB);
                        } else {
                            String string = viewB.getClass().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "biggest.javaClass.toString()");
                            if (StringsKt.contains$default(string, "RecyclerView", false, 2, (Object) null)) {
                                u2Var.a.f("Found a RecyclerView, returning as biggest: " + viewB);
                            } else {
                                String string2 = viewB.getClass().toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "biggest.javaClass.toString()");
                                if (StringsKt.contains$default(string2, "AndroidComposeView", false, 2, (Object) null)) {
                                    u2Var.a.f("Found an AndroidComposeView, returning as biggest: " + viewB);
                                } else if (viewB instanceof ViewGroup) {
                                    u2Var.a.f("Adding child for processing: " + viewB);
                                    arrayBlockingQueue.add(viewB);
                                } else {
                                    u2Var.a.f("Found biggest child, returning parent: " + viewGroup);
                                }
                            }
                        }
                        viewGroup = viewB;
                    }
                }
            }
            if (viewGroup != null) {
                viewGroup2 = viewGroup;
            }
            String strA = wi.a(viewGroup2, "id_".concat(viewGroup2.getClass().getSimpleName()));
            Intrinsics.checkNotNullExpressionValue(strA, "getResourceEntryName(\n  …simpleName,\n            )");
            builderBuildUpon.appendPath(strA);
        }
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "ub");
        if (str != null && str.length() != 0) {
            builderBuildUpon.appendQueryParameter("title", str);
        }
        String string3 = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "ub.toString()");
        this.c.f("Complete Path: " + string3);
        return string3;
    }
}
