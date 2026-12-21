package com.contentsquare.android.sdk;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.contentsquare.android.core.features.logging.Logger;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0174f implements Function1<ViewGroup, String> {

    @NotNull
    public final Activity a;

    @NotNull
    public final String b;

    @NotNull
    public final L3 c;

    public C0174f(@NotNull Activity activity, @NotNull String str, @NotNull L3 l3) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(l3, "pathGenerator");
        this.a = activity;
        this.b = str;
        this.c = l3;
    }

    public final Object invoke(Object obj) {
        ViewGroup viewGroup;
        Logger logger;
        StringBuilder sb;
        Logger logger2;
        StringBuilder sb2;
        ViewGroup viewGroup2 = (ViewGroup) obj;
        L3 l3 = this.c;
        Activity activity = this.a;
        String str = this.b;
        l3.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "pageTitle");
        Uri uri = Uri.parse("app-and://" + l3.a.getPackageName());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(PROTOCOL + appId)");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "activity.javaClass.simpleName");
        builderBuildUpon.appendPath(StringsKt.replace$default(simpleName, "Activity", "", false, 4, (Object) null));
        if (viewGroup2 != null) {
            v8 v8Var = l3.b;
            v8Var.getClass();
            Intrinsics.checkNotNullParameter(viewGroup2, "root");
            ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
            arrayBlockingQueue.add(viewGroup2);
            v8Var.a.d("Finding the biggest segment in " + viewGroup2);
            loop0: while (true) {
                viewGroup = null;
                while (true) {
                    if (viewGroup != null || arrayBlockingQueue.isEmpty()) {
                        break loop0;
                    }
                    Object objPoll = arrayBlockingQueue.poll();
                    Intrinsics.checkNotNull(objPoll);
                    viewGroup = (ViewGroup) objPoll;
                    View viewA = v8Var.a(viewGroup);
                    if (viewA == null) {
                        logger = v8Var.a;
                        sb = new StringBuilder("No biggest child, returning: ");
                    } else {
                        if (viewA instanceof AdapterView) {
                            logger2 = v8Var.a;
                            sb2 = new StringBuilder("Found an AdapterView, returning as biggest: ");
                        } else {
                            String string = viewA.getClass().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "biggest.javaClass.toString()");
                            if (StringsKt.contains$default(string, "RecyclerView", false, 2, (Object) null)) {
                                logger2 = v8Var.a;
                                sb2 = new StringBuilder("Found a RecyclerView, returning as biggest: ");
                            } else {
                                String string2 = viewA.getClass().toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "biggest.javaClass.toString()");
                                if (StringsKt.contains$default(string2, "AndroidComposeView", false, 2, (Object) null)) {
                                    logger2 = v8Var.a;
                                    sb2 = new StringBuilder("Found an AndroidComposeView, returning as biggest: ");
                                } else if (viewA instanceof ViewGroup) {
                                    v8Var.a.d("Adding child for processing: " + viewA);
                                    arrayBlockingQueue.add(viewA);
                                } else {
                                    logger = v8Var.a;
                                    sb = new StringBuilder("Found biggest child, returning parent: ");
                                }
                            }
                        }
                        sb2.append(viewA);
                        logger2.d(sb2.toString());
                        viewGroup = viewA;
                    }
                    sb.append(viewGroup);
                    logger.d(sb.toString());
                }
            }
            if (viewGroup != null) {
                viewGroup2 = viewGroup;
            }
            String strA = I4.a(viewGroup2, "id_".concat(viewGroup2.getClass().getSimpleName()));
            Intrinsics.checkNotNullExpressionValue(strA, "getResourceEntryName(\n  …simpleName,\n            )");
            builderBuildUpon.appendPath(strA);
        }
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "ub");
        if (str != null && str.length() != 0) {
            builderBuildUpon.appendQueryParameter("title", str);
        }
        String string3 = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "ub.toString()");
        l3.c.d("Complete Path: " + string3);
        return string3;
    }
}
