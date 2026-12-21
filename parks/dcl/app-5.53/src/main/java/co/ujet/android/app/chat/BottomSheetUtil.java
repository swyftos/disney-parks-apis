package co.ujet.android.app.chat;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import co.ujet.android.app.chat.view.ChatOptionsMenuView;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/chat/BottomSheetUtil;", "", "<init>", "()V", "BottomSheetListener", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class BottomSheetUtil {
    public static BottomSheetListener a;
    public static boolean b;
    public static boolean c;
    public static BottomSheetBehavior d;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/BottomSheetUtil$BottomSheetListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface BottomSheetListener {
        void a();

        void b();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/chat/BottomSheetUtil$Companion;", "", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/FrameLayout;", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static void a(Context context, final CoordinatorLayout coordinatorLayout, View view, final BottomSheetListener bottomSheetListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(view, MessagingConstants.ContentCard.UIKeys.CONTENT);
            Intrinsics.checkNotNullParameter(bottomSheetListener, "listener");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
            if (BottomSheetUtil.d != null) {
                return;
            }
            BottomSheetUtil.b = true;
            BottomSheetUtil.a = bottomSheetListener;
            bottomSheetListener.b();
            BuildersKt.launch$default(CoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new BottomSheetUtil$Companion$addBottomSheet$1(view, null), 3, (Object) null);
            BottomSheetUtil.c = view instanceof ChatOptionsMenuView;
            final FrameLayout frameLayout = new FrameLayout(context);
            CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            layoutParams.setBehavior(new BottomSheetBehavior());
            frameLayout.setLayoutParams(layoutParams);
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.app.chat.BottomSheetUtil$Companion$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BottomSheetUtil.Companion.a(view2);
                }
            });
            frameLayout.addView(view);
            if (coordinatorLayout != null) {
                coordinatorLayout.addView(frameLayout);
            }
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            bottomSheetBehaviorFrom.setState(4);
            BuildersKt.launch$default(CoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new BottomSheetUtil$Companion$addBottomSheet$2$1(bottomSheetBehaviorFrom, null), 3, (Object) null);
            BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: co.ujet.android.app.chat.BottomSheetUtil$Companion$addBottomSheet$2$2
                public final void onSlide(View view2, float f) {
                    Intrinsics.checkNotNullParameter(view2, "bottomSheet");
                }

                public final void onStateChanged(View view2, int i) {
                    BottomSheetBehavior bottomSheetBehavior;
                    Intrinsics.checkNotNullParameter(view2, "bottomSheet");
                    if (i == 4) {
                        frameLayout.removeAllViews();
                        CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                        if (coordinatorLayout2 != null) {
                            coordinatorLayout2.removeView(view2);
                        }
                        CoroutineScopeKt.cancel$default(CoroutineScope, (CancellationException) null, 1, (Object) null);
                        BottomSheetBehavior.BottomSheetCallback bottomSheetCallback2 = (BottomSheetBehavior.BottomSheetCallback) objectRef.element;
                        if (bottomSheetCallback2 != null && (bottomSheetBehavior = BottomSheetUtil.d) != null) {
                            bottomSheetBehavior.removeBottomSheetCallback(bottomSheetCallback2);
                        }
                        BottomSheetUtil.d = null;
                        BottomSheetUtil.b = false;
                        bottomSheetListener.a();
                    }
                }
            };
            objectRef.element = bottomSheetCallback;
            Intrinsics.checkNotNull(bottomSheetCallback, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback");
            bottomSheetBehaviorFrom.addBottomSheetCallback(bottomSheetCallback);
            BottomSheetUtil.d = bottomSheetBehaviorFrom;
        }

        public static final void a(View view) {
        }

        public static void a() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetUtil.d;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setState(4);
            }
            BottomSheetUtil.d = null;
            BottomSheetListener bottomSheetListener = BottomSheetUtil.a;
            if (bottomSheetListener != null) {
                bottomSheetListener.a();
            }
        }
    }
}
