package androidx.compose.foundation.text.contextmenu;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import androidx.autofill.HintConstants;
import androidx.compose.ui.text.TextRange;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: ProcessText.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010 \u001a\u00020!H\u0002J\u0016\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\u0006J\u0014\u0010%\u001a\u00020\u0014*\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0014\u0010%\u001a\u00020\u0014*\u00020&2\u0006\u0010\t\u001a\u00020\u0006H\u0002RE\u0010\u0004\u001a#\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0093\u0001\u0010\u0011\u001aq\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006'"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/ProcessTextApi23Impl;", "", "<init>", "()V", "processTextActivitiesQuery", "Lkotlin/Function1;", "Landroid/content/Context;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "context", "", "Landroid/content/pm/ResolveInfo;", "getProcessTextActivitiesQuery$annotations", "getProcessTextActivitiesQuery", "()Lkotlin/jvm/functions/Function1;", "setProcessTextActivitiesQuery", "(Lkotlin/jvm/functions/Function1;)V", "onClickProcessTextItem", "Lkotlin/Function5;", "resolveInfo", "", "editable", "", "text", "Landroidx/compose/ui/text/TextRange;", "textRange", "", "getOnClickProcessTextItem$annotations", "getOnClickProcessTextItem", "()Lkotlin/jvm/functions/Function5;", "setOnClickProcessTextItem", "(Lkotlin/jvm/functions/Function5;)V", "createProcessTextIntent", "Landroid/content/Intent;", "createProcessTextIntentForResolveInfo", "info", "queryProcessTextActivities", "hasPermission", "Landroid/content/pm/ActivityInfo;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProcessTextApi23Impl {
    public static final int $stable = 0;
    public static final ProcessTextApi23Impl INSTANCE = null;
    private static Function5<? super Context, ? super ResolveInfo, ? super Boolean, ? super CharSequence, ? super TextRange, Unit> onClickProcessTextItem;
    private static Function1<? super Context, ? extends List<? extends ResolveInfo>> processTextActivitiesQuery;

    public static /* synthetic */ List $r8$lambda$IdwnbH1PxPVUw4trC_ec4RZeJmI(Context r0) {
        return processTextActivitiesQuery$lambda$1(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$_v3V4gZHDGgy2c22L9DA3B8-5OI, reason: not valid java name */
    public static /* synthetic */ Unit m1660$r8$lambda$_v3V4gZHDGgy2c22L9DA3B85OI(Context r0, ResolveInfo r1, boolean r2, CharSequence r3, TextRange r4) {
        return onClickProcessTextItem$lambda$2(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void getOnClickProcessTextItem$annotations() {
    }

    public static /* synthetic */ void getProcessTextActivitiesQuery$annotations() {
    }

    private ProcessTextApi23Impl() {
    }

    public final Function1<Context, List<ResolveInfo>> getProcessTextActivitiesQuery() {
        return processTextActivitiesQuery;
    }

    public final void setProcessTextActivitiesQuery(Function1<? super Context, ? extends List<? extends ResolveInfo>> r1) {
        processTextActivitiesQuery = r1;
    }

    static {
        INSTANCE = new ProcessTextApi23Impl();
        processTextActivitiesQuery = new ProcessTextApi23Impl$$ExternalSyntheticLambda0();
        onClickProcessTextItem = new ProcessTextApi23Impl$$ExternalSyntheticLambda1();
        $stable = 8;
    }

    private static final List processTextActivitiesQuery$lambda$1(Context r7) {
        int r2 = 0;
        List<ResolveInfo> r0 = r7.getPackageManager().queryIntentActivities(INSTANCE.createProcessTextIntent(), 0);
        ArrayList r1 = new ArrayList(r0.size());
        int r3 = r0.size();
    L3:
        if (r2 >= r3) goto L9;
        ResolveInfo r4 = r0.get(r2);
        ProcessTextApi23Impl r6 = INSTANCE;
        if (r6.hasPermission(r4, r7) == false) goto L7;
        r1.add(r4);
    L7:
        r2 = r2 + 1;
        goto L3
    L9:
        return r1;
    }

    public final Function5<Context, ResolveInfo, Boolean, CharSequence, TextRange, Unit> getOnClickProcessTextItem() {
        return onClickProcessTextItem;
    }

    public final void setOnClickProcessTextItem(Function5<? super Context, ? super ResolveInfo, ? super Boolean, ? super CharSequence, ? super TextRange, Unit> r1) {
        onClickProcessTextItem = r1;
    }

    private static final Unit onClickProcessTextItem$lambda$2(Context r3, ResolveInfo r4, boolean r5, CharSequence r6, TextRange r7) {
        String r8 = r6.subSequence(TextRange.getMin-impl(r7.unbox-impl()), TextRange.getMax-impl(r7.unbox-impl())).toString();
        Intent r9 = INSTANCE.createProcessTextIntentForResolveInfo(r4, r5);
        r9.putExtra("android.intent.extra.PROCESS_TEXT", r8);
        r3.startActivity(r9);
        return Unit.INSTANCE;
    }

    private final Intent createProcessTextIntent() {
        return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
    }

    public final Intent createProcessTextIntentForResolveInfo(ResolveInfo r2, boolean r3) {
        return createProcessTextIntent().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", r3).setClassName(r2.activityInfo.packageName, r2.activityInfo.name);
    }

    public final List<ResolveInfo> queryProcessTextActivities(Context r1) {
        return (List) processTextActivitiesQuery.invoke(r1);
    }

    private final boolean hasPermission(ResolveInfo r3, Context r4) {
        if (r4.getPackageName().equals(r3.activityInfo.packageName) == false) goto L5;
        return true;
    L5:
        if (hasPermission(r3.activityInfo, r4) == true) goto L11;
        return false;
    L11:
        return true;
    }

    private final boolean hasPermission(ActivityInfo r1, Context r2) {
        if (r1.exported == true) goto L5;
        return false;
    L5:
        if (r1.permission != null) goto L7;
        return true;
    L7:
        if (r2.checkSelfPermission(r1.permission) != 0) goto L13;
        return true;
    L13:
        return false;
    }
}
