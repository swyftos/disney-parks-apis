package com.contentsquare.android.sdk;

import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import com.contentsquare.android.core.communication.sessionreplay.ViewLight;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import com.contentsquare.android.core.utils.SystemInstantiable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nAndroidViewToViewLightConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewToViewLightConverter.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/AndroidViewToViewLightConverter\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,359:1\n179#2,2:360\n*S KotlinDebug\n*F\n+ 1 AndroidViewToViewLightConverter.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/AndroidViewToViewLightConverter\n*L\n305#1:360,2\n*E\n"})
public final class C0323u {

    @NotNull
    public final SystemInstantiable a;

    @NotNull
    public final Z2 b;

    @Nullable
    public final ComposeInterface c;

    @Nullable
    public final C0351x d;

    @NotNull
    public final int[] e;

    @NotNull
    public final C0298r4 f;

    @NotNull
    public final I3 g;
    public boolean h;

    public C0323u(@NotNull SystemInstantiable systemInstantiable, @NotNull Z2 z2, @Nullable ComposeInterface composeInterface, @Nullable C0351x c0351x) {
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(z2, "maskingParameter");
        this.a = systemInstantiable;
        this.b = z2;
        this.c = composeInterface;
        this.d = c0351x;
        this.e = new int[2];
        this.f = new C0298r4();
        this.g = new I3(new J3());
    }

    @NotNull
    public final ViewLight a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.SNAPSHOT_CAPTURE_SR);
        view.getLocationInWindow(this.e);
        int[] iArr = this.e;
        int i = iArr[0];
        int i2 = iArr[1];
        int width = view.getWidth() + i;
        int height = view.getHeight() + this.e[1];
        int[] iArr2 = this.e;
        return a(i, i2, width, height, view, iArr2[0], iArr2[1], this.b.a.getBoolean(PreferencesKey.SESSION_REPLAY_DEFAULT_MASKING, true));
    }

    public final void a(View view, int i, int i2, int i3, int i4, ViewLight viewLight) {
        view.getLocationInWindow(this.e);
        if (view.getVisibility() == 0) {
            C0298r4 c0298r4 = this.f;
            int[] iArr = this.e;
            int i5 = iArr[0];
            int i6 = iArr[1];
            int width = view.getWidth();
            int height = view.getHeight();
            c0298r4.getClass();
            if (width + i5 <= i || height + i6 <= i2 || i5 >= i + i3 || i6 >= i2 + i4) {
                return;
            }
            int[] iArr2 = this.e;
            ViewLight viewLightA = a(i, i2, i3, i4, view, iArr2[0], iArr2[1], viewLight.getIsMasked());
            viewLightA.setParentId(viewLight.getRecordingId());
            viewLightA.setIndexInParent(viewLight.getChildren().size());
            viewLight.getChildren().add(viewLightA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00de  */
    public final ViewLight a(int i, int i2, int i3, int i4, View view, int i5, int i6, boolean z) {
        boolean z2;
        boolean zBooleanValue;
        int posX;
        int posY;
        int width;
        int height;
        Object next;
        ViewLight viewLightObtain = ViewLight.INSTANCE.obtain();
        viewLightObtain.setRecordingId(this.a.identityHashCode(view));
        viewLightObtain.setWebView(Reflection.getOrCreateKotlinClass(WebView.class).isInstance(view));
        if (this.h) {
            viewLightObtain.setClassName(view.getClass().getSimpleName());
            I3 i7 = this.g;
            i7.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            StringBuilder sb = new StringBuilder();
            i7.a(view, sb, false);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "data.toString()");
            viewLightObtain.setIncrementalPath(string);
        }
        viewLightObtain.setClickable(view.isClickable() || view.isLongClickable());
        C0298r4.a aVarA = this.f.a(i5, i6, view.getWidth(), view.getHeight(), i, i2, i3, i4);
        Intrinsics.checkNotNullExpressionValue(aVarA, "rectangleMaths.clip(\n   … clippingHeight\n        )");
        viewLightObtain.setPosX(aVarA.a.left);
        viewLightObtain.setPosY(aVarA.a.top);
        viewLightObtain.setWidth(aVarA.a.width());
        viewLightObtain.setHeight(aVarA.a.height());
        viewLightObtain.setClippedPercentage(aVarA.b);
        C0351x c0351x = this.d;
        if (c0351x != null) {
            Intrinsics.checkNotNullParameter(view, "view");
            c0351x.b.getClass();
            if (C0342w.a(view)) {
                long jIdentityHashCode = c0351x.a.identityHashCode(view);
                if (!c0351x.d.containsKey(Long.valueOf(jIdentityHashCode))) {
                    c0351x.d.put(Long.valueOf(jIdentityHashCode), new WeakReference(view));
                }
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        viewLightObtain.setVisible(view.getVisibility() == 0);
        boolean z3 = view instanceof ViewGroup;
        viewLightObtain.setViewAlpha((z3 && (view.getBackground() instanceof ColorDrawable)) ? view.getAlpha() : 1.0f);
        viewLightObtain.setAnimating(z2);
        if (z3) {
            viewLightObtain.setClipChildren(((ViewGroup) view).getClipChildren());
        }
        Z2 z4 = this.b;
        z4.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        Boolean bool = (Boolean) z4.b.get(view);
        if (bool == null) {
            List<Z2.a> list = z4.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Z2.a) obj).a.isInstance(view)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                zBooleanValue = z;
            } else {
                if (arrayList.isEmpty()) {
                    zBooleanValue = false;
                    break;
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zBooleanValue = false;
                        break;
                    }
                    if (((Z2.a) it.next()).b) {
                        zBooleanValue = true;
                        break;
                    }
                }
            }
        } else {
            zBooleanValue = bool.booleanValue();
        }
        viewLightObtain.setMasked(zBooleanValue);
        ComposeInterface composeInterface = this.c;
        if (composeInterface != null && composeInterface.isComposeRootView(view) && z3) {
            ViewGroup viewGroup = (ViewGroup) view;
            ComposeInterface composeInterface2 = this.c;
            if (composeInterface2 != null) {
                composeInterface2.processComposeTree(viewGroup, viewLightObtain, this.h);
                Iterator it2 = ViewGroupKt.getChildren(viewGroup).iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!composeInterface2.isAndroidViewsHandler((View) next));
                ViewGroup viewGroup2 = next instanceof ViewGroup ? (ViewGroup) next : null;
                if (viewGroup2 != null) {
                    a(viewGroup2, i, i2, i3, i4, viewLightObtain);
                    if (viewLightObtain.getChildren().size() == 2) {
                        viewLightObtain.getChildren().get(1).setTransparent(true);
                    }
                }
            }
        } else if (z3) {
            ViewGroup viewGroup3 = (ViewGroup) view;
            if (viewGroup3.getClipChildren()) {
                posX = viewLightObtain.getPosX();
                posY = viewLightObtain.getPosY();
                width = viewLightObtain.getWidth();
                height = viewLightObtain.getHeight();
            } else {
                posX = i;
                posY = i2;
                width = i3;
                height = i4;
            }
            int childCount = viewGroup3.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = viewGroup3.getChildAt(i8);
                Intrinsics.checkNotNullExpressionValue(childAt, "child");
                a(childAt, posX, posY, width, height, viewLightObtain);
            }
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            viewLightObtain.setText(textView.getText());
            viewLightObtain.setErrorText(textView.getError());
            viewLightObtain.setHintText(textView.getHint());
            Editable editableText = textView.getEditableText();
            viewLightObtain.setEditableText(editableText != null ? editableText.toString() : null);
        }
        return viewLightObtain;
    }
}
