package androidx.core.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a2\u0010\b\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a2\u0010\t\u001a\u00020\n*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a2\u0010\u000b\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a2\u0010\f\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u0004H\u0086\b\u001a5\u0010\r\u001a\u00020\u0001*\u00020\u00022\b\b\u0003\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u0010\u001a\u00020\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000f2\b\b\u0003\u0010\u0012\u001a\u00020\u000fH\u0086\b\u001a5\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\b\b\u0003\u0010\u0014\u001a\u00020\u000f2\b\b\u0003\u0010\u0010\u001a\u00020\u000f2\b\b\u0003\u0010\u0015\u001a\u00020\u000f2\b\b\u0003\u0010\u0012\u001a\u00020\u000fH\u0086\b\u001a\u0017\u0010\u0016\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0017\u001a\u00020\u000fH\u0086\b\u001a%\u0010\u0018\u001a\u00020\u0019*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\b\u0004\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u001cH\u0086\b\u001a \u0010\u001d\u001a\u00020\u0019*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u001c\u001a\u0014\u0010\u001e\u001a\u00020\u001f*\u00020\u00022\b\b\u0002\u0010 \u001a\u00020!\u001a&\u0010,\u001a\u00020\u0001*\u00020\u00022\u0017\u0010-\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b/H\u0086\b\u001a7\u0010,\u001a\u00020\u0001\"\n\b\u0000\u00100\u0018\u0001*\u00020.*\u00020\u00022\u0017\u0010-\u001a\u0013\u0012\u0004\u0012\u0002H0\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b/H\u0087\b¢\u0006\u0002\b1\"*\u0010$\u001a\u00020#*\u00020\u00022\u0006\u0010\"\u001a\u00020#8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'\"*\u0010(\u001a\u00020#*\u00020\u00022\u0006\u0010\"\u001a\u00020#8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010%\"\u0004\b)\u0010'\"*\u0010*\u001a\u00020#*\u00020\u00022\u0006\u0010\"\u001a\u00020#8Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'\"\u0016\u00102\u001a\u00020\u000f*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b3\u00104\"\u0016\u00105\u001a\u00020\u000f*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b6\u00104\"\u0016\u00107\u001a\u00020\u000f*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b8\u00104\"\u0016\u00109\u001a\u00020\u000f*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b:\u00104\"\u0016\u0010;\u001a\u00020\u000f*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b<\u00104\"\u0016\u0010=\u001a\u00020\u000f*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b>\u00104\"\u001b\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bB\u0010C\"\u001b\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00020@*\u00020\u00028F¢\u0006\u0006\u001a\u0004\bE\u0010C¨\u0006F"}, d2 = {"doOnNextLayout", "", "Landroid/view/View;", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "view", "doOnLayout", "doOnPreDraw", "Landroidx/core/view/OneShotPreDrawListener;", "doOnAttach", "doOnDetach", "updatePaddingRelative", "start", "", "top", "end", "bottom", "updatePadding", "left", "right", "setPadding", "size", "postDelayed", "Ljava/lang/Runnable;", "delayInMillis", "", "Lkotlin/Function0;", "postOnAnimationDelayed", "drawToBitmap", "Landroid/graphics/Bitmap;", "config", "Landroid/graphics/Bitmap$Config;", "value", "", "isVisible", "(Landroid/view/View;)Z", "setVisible", "(Landroid/view/View;Z)V", "isInvisible", "setInvisible", "isGone", "setGone", "updateLayoutParams", "block", "Landroid/view/ViewGroup$LayoutParams;", "Lkotlin/ExtensionFunctionType;", "T", "updateLayoutParamsTyped", "marginLeft", "getMarginLeft", "(Landroid/view/View;)I", "marginTop", "getMarginTop", "marginRight", "getMarginRight", "marginBottom", "getMarginBottom", "marginStart", "getMarginStart", "marginEnd", "getMarginEnd", "ancestors", "Lkotlin/sequences/Sequence;", "Landroid/view/ViewParent;", "getAncestors", "(Landroid/view/View;)Lkotlin/sequences/Sequence;", "allViews", "getAllViews", "core-ktx_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewKt {
    /* JADX INFO: renamed from: $r8$lambda$dpsg06okbB847jib5cr-d0X1meI, reason: not valid java name */
    public static /* synthetic */ void m2603$r8$lambda$dpsg06okbB847jib5crd0X1meI(Function0 r0) {
        postOnAnimationDelayed$lambda$1(r0);
    }

    public static final void doOnNextLayout(View r1, final Function1<? super View, Unit> r2) {
        r1.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC02341(r2));
    }

    public static final void doOnLayout(View r1, final Function1<? super View, Unit> r2) {
        if (r1.isLaidOut() == true) goto L5;
    L8:
        r1.addOnLayoutChangeListener(new ViewKt$doOnLayout$$inlined$doOnNextLayout$1(r2));
        return;
    L5:
        if (r1.isLayoutRequested() == true) goto L8;
        r2.invoke(r1);
    }

    public static final OneShotPreDrawListener doOnPreDraw(final View r1, final Function1<? super View, Unit> r2) {
        return OneShotPreDrawListener.add(r1, new RunnableC02351(r2, r1));
    }

    public static final void doOnAttach(final View r1, final Function1<? super View, Unit> r2) {
        if (r1.isAttachedToWindow() == false) goto L6;
        r2.invoke(r1);
        return;
    L6:
        r1.addOnAttachStateChangeListener(new AnonymousClass1(r1, r2));
    }

    public static final void doOnDetach(final View r1, final Function1<? super View, Unit> r2) {
        if (r1.isAttachedToWindow() == true) goto L6;
        r2.invoke(r1);
        return;
    L6:
        r1.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC02331(r1, r2));
    }

    public static /* synthetic */ void updatePaddingRelative$default(View r0, int r1, int r2, int r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.getPaddingStart();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.getPaddingTop();
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.getPaddingEnd();
    L12:
        if ((r5 & 8) == 0) goto L14;
        r4 = r0.getPaddingBottom();
    L14:
        r0.setPaddingRelative(r1, r2, r3, r4);
    }

    public static final void updatePaddingRelative(View r0, int r1, int r2, int r3, int r4) {
        r0.setPaddingRelative(r1, r2, r3, r4);
    }

    public static /* synthetic */ void updatePadding$default(View r0, int r1, int r2, int r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.getPaddingLeft();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.getPaddingTop();
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.getPaddingRight();
    L12:
        if ((r5 & 8) == 0) goto L14;
        r4 = r0.getPaddingBottom();
    L14:
        r0.setPadding(r1, r2, r3, r4);
    }

    public static final void updatePadding(View r0, int r1, int r2, int r3, int r4) {
        r0.setPadding(r1, r2, r3, r4);
    }

    public static final void setPadding(View r0, int r1) {
        r0.setPadding(r1, r1, r1, r1);
    }

    public static final Runnable postDelayed(View r1, long r2, final Function0<Unit> r4) {
        Runnable r0 = new ViewKt$postDelayed$runnable$1(r4);
        r1.postDelayed(r0, r2);
        return r0;
    }

    public static final Runnable postOnAnimationDelayed(View r1, long r2, final Function0<Unit> r4) {
        Runnable r0 = new ViewKt$$ExternalSyntheticLambda0(r4);
        r1.postOnAnimationDelayed(r0, r2);
        return r0;
    }

    private static final void postOnAnimationDelayed$lambda$1(Function0 r0) {
        r0.invoke();
    }

    public static /* synthetic */ Bitmap drawToBitmap$default(View r0, Bitmap.Config r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = Bitmap.Config.ARGB_8888;
    L6:
        return drawToBitmap(r0, r1);
    }

    public static final Bitmap drawToBitmap(View r3, Bitmap.Config r4) {
        if (r3.isLaidOut() == false) goto L7;
        Bitmap r5 = Bitmap.createBitmap(r3.getWidth(), r3.getHeight(), r4);
        Canvas r0 = new Canvas(r5);
        r0.translate(-r3.getScrollX(), -r3.getScrollY());
        r3.draw(r0);
        return r5;
    L7:
        throw new IllegalStateException("View needs to be laid out before calling drawToBitmap()");
    }

    public static final boolean isVisible(View r0) {
        if (r0.getVisibility() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void setVisible(View r0, boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 0;
    L5:
        r0.setVisibility(r2);
        return;
    L4:
        r2 = 8;
        goto L5
    }

    public static final boolean isInvisible(View r1) {
        if (r1.getVisibility() != 4) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void setInvisible(View r0, boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 4;
    L5:
        r0.setVisibility(r2);
        return;
    L4:
        r2 = 0;
        goto L5
    }

    public static final boolean isGone(View r1) {
        if (r1.getVisibility() != 8) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void setGone(View r0, boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 8;
    L5:
        r0.setVisibility(r2);
        return;
    L4:
        r2 = 0;
        goto L5
    }

    public static final /* synthetic */ <T extends ViewGroup.LayoutParams> void updateLayoutParamsTyped(View r3, Function1<? super T, Unit> r4) {
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.reifiedOperationMarker(1, "T");
        r4.invoke(r0);
        r3.setLayoutParams(r0);
    }

    public static final int getMarginLeft(View r1) {
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r2;
    L6:
        if (r3 != null) goto L8;
        return 0;
    L8:
        return r3.leftMargin;
    L5:
        r3 = null;
        goto L6
    }

    public static final int getMarginTop(View r1) {
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r2;
    L6:
        if (r3 != null) goto L8;
        return 0;
    L8:
        return r3.topMargin;
    L5:
        r3 = null;
        goto L6
    }

    public static final int getMarginRight(View r1) {
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r2;
    L6:
        if (r3 != null) goto L8;
        return 0;
    L8:
        return r3.rightMargin;
    L5:
        r3 = null;
        goto L6
    }

    public static final int getMarginBottom(View r1) {
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L5;
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r2;
    L6:
        if (r3 != null) goto L8;
        return 0;
    L8:
        return r3.bottomMargin;
    L5:
        r3 = null;
        goto L6
    }

    public static final int getMarginStart(View r1) {
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return 0;
    L5:
        return ((ViewGroup.MarginLayoutParams) r2).getMarginStart();
    }

    public static final int getMarginEnd(View r1) {
        ViewGroup.LayoutParams r2 = r1.getLayoutParams();
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == true) goto L5;
        return 0;
    L5:
        return ((ViewGroup.MarginLayoutParams) r2).getMarginEnd();
    }

    public static final Sequence<ViewParent> getAncestors(View r1) {
        return SequencesKt.generateSequence(r1.getParent(), ViewKt$ancestors$1.INSTANCE);
    }

    public static final Sequence<View> getAllViews(View r2) {
        return SequencesKt.sequence(new ViewKt$allViews$1(r2, null));
    }

    public static final void updateLayoutParams(View r1, Function1<? super ViewGroup.LayoutParams, Unit> r2) {
        ViewGroup.LayoutParams r0 = r1.getLayoutParams();
        if (r0 == null) goto L7;
        r2.invoke(r0);
        r1.setLayoutParams(r0);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
