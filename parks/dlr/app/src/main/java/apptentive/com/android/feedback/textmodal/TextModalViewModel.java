package apptentive.com.android.feedback.textmodal;

import ab.g;
import android.graphics.Bitmap;
import android.text.Spanned;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import apptentive.com.android.core.l;
import apptentive.com.android.core.n;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import apptentive.com.android.feedback.EngagementResult;
import apptentive.com.android.feedback.PrefetchManager;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 a2\u00020\u0001:\u0002baB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0013\u001a\f\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0015¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b*\u0010\u0018J\r\u0010+\u001a\u00020\u000f¢\u0006\u0004\b+\u0010,R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0016\u00103\u001a\u0004\u0018\u0001028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0017\u00108\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010,R\u0016\u0010<\u001a\u0004\u0018\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0019\u0010D\u001a\u0004\u0018\u00010C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010H\u001a\u0004\u0018\u00010C8\u0006¢\u0006\f\n\u0004\bH\u0010E\u001a\u0004\bI\u0010GR\u0019\u0010J\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR0\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010/R\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020Z0\\8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "codePoint", "", "", "data", "actionId", "", "engageCodePoint", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "action", "", "index", "Lkotlin/Function0;", "Lapptentive/com/android/core/Callback;", "createActionCallback", "(Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;I)Lkotlin/jvm/functions/Function0;", "", "deviceDensity", "getDeviceDensity", "(F)F", "onCancel", "Landroid/widget/ImageView$ScaleType;", "getImageScaleType", "()Landroid/widget/ImageView$ScaleType;", "Landroid/widget/LinearLayout$LayoutParams;", "currentLayoutParams", "imageHeight", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "(Landroid/widget/LinearLayout$LayoutParams;I)Landroid/view/ViewGroup$LayoutParams;", "paddingFromDimen", "getPadding", "(F)I", "maxModalHeight", "defaultModalHeight", "getModalHeight", "(II)I", "getScalingFactor", "getAlternateTextGravity", "()I", "Lapptentive/com/android/core/n;", "dismissInteraction", "Lapptentive/com/android/core/n;", "getDismissInteraction", "()Lapptentive/com/android/core/n;", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "Lapptentive/com/android/feedback/textmodal/TextModalModel;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/textmodal/TextModalModel;", "maxHeight", "I", "getMaxHeight", "Lapptentive/com/android/feedback/textmodal/LayoutOptions;", "scaleType", "Lapptentive/com/android/feedback/textmodal/LayoutOptions;", "scale", "Ljava/lang/Integer;", "", "isWiderImage", "Z", "Landroid/text/Spanned;", NotificationUtils.TITLE_DEFAULT, "Landroid/text/Spanned;", "getTitle", "()Landroid/text/Spanned;", "message", "getMessage", "alternateText", "Ljava/lang/String;", "getAlternateText", "()Ljava/lang/String;", "", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel;", "actions", "Ljava/util/List;", "getActions", "()Ljava/util/List;", "onDismiss", "Lkotlin/jvm/functions/Function0;", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "setOnDismiss", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/graphics/Bitmap;", "noteHeaderEvent", "Landroidx/lifecycle/m0;", "noteHeaderBitmapStream", "Landroidx/lifecycle/m0;", "getNoteHeaderBitmapStream", "()Landroidx/lifecycle/m0;", "Companion", "ActionModel", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TextModalViewModel extends r1 {

    @NotNull
    public static final String CODE_POINT_CANCEL = "cancel";

    @NotNull
    public static final String CODE_POINT_DISMISS = "dismiss";

    @NotNull
    public static final String CODE_POINT_EVENT = "event";

    @NotNull
    public static final String CODE_POINT_INTERACTION = "interaction";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DATA_ACTION_ID = "action_id";

    @NotNull
    private static final String DATA_ACTION_INTERACTION_ID = "invoked_interaction_id";

    @NotNull
    private static final String DATA_ACTION_LABEL = "label";

    @NotNull
    private static final String DATA_ACTION_POSITION = "position";
    public static final int MAX_IMAGE_WIDTH = 1000;

    @NotNull
    private final List<ActionModel> actions;

    @Nullable
    private final String alternateText;

    @Nullable
    private final EngagementContext context;

    @NotNull
    private final n<Unit> dismissInteraction = new n<>();

    @NotNull
    private final TextModalModel interaction;
    private boolean isWiderImage;
    private final int maxHeight;

    @Nullable
    private final Spanned message;

    @NotNull
    private final m0<Bitmap> noteHeaderBitmapStream;

    @NotNull
    private final n<Bitmap> noteHeaderEvent;

    @Nullable
    private Function0<Unit> onDismiss;

    @Nullable
    private final Integer scale;

    @Nullable
    private final LayoutOptions scaleType;

    @Nullable
    private final Spanned title;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\r\u000eB!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0002\u0010\bR\u001e\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel;", "", NotificationUtils.TITLE_DEFAULT, "", "callback", "Lkotlin/Function0;", "", "Lapptentive/com/android/core/Callback;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getCallback", "()Lkotlin/jvm/functions/Function0;", "getTitle", "()Ljava/lang/String;", "DismissActionModel", "OtherActionModel", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel$DismissActionModel;", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel$OtherActionModel;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class ActionModel {

        @NotNull
        private final Function0<Unit> callback;

        @NotNull
        private final String title;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006H\u0086\u0002J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel$DismissActionModel;", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel;", NotificationUtils.TITLE_DEFAULT, "", "callback", "Lkotlin/Function0;", "", "Lapptentive/com/android/core/Callback;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getCallback", "()Lkotlin/jvm/functions/Function0;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "invoke", "toString", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class DismissActionModel extends ActionModel {

            @NotNull
            private final Function0<Unit> callback;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DismissActionModel(@NotNull String str, @NotNull Function0<Unit> function0) {
                super(str, function0, null);
                Intrinsics.checkNotNullParameter(str, NotificationUtils.TITLE_DEFAULT);
                Intrinsics.checkNotNullParameter(function0, "callback");
                this.title = str;
                this.callback = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DismissActionModel copy$default(DismissActionModel dismissActionModel, String str, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = dismissActionModel.getTitle();
                }
                if ((i & 2) != 0) {
                    function0 = dismissActionModel.getCallback();
                }
                return dismissActionModel.copy(str, function0);
            }

            @NotNull
            public final String component1() {
                return getTitle();
            }

            @NotNull
            public final Function0<Unit> component2() {
                return getCallback();
            }

            @NotNull
            public final DismissActionModel copy(@NotNull String title, @NotNull Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(title, NotificationUtils.TITLE_DEFAULT);
                Intrinsics.checkNotNullParameter(callback, "callback");
                return new DismissActionModel(title, callback);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DismissActionModel)) {
                    return false;
                }
                DismissActionModel dismissActionModel = (DismissActionModel) other;
                return Intrinsics.areEqual(getTitle(), dismissActionModel.getTitle()) && Intrinsics.areEqual(getCallback(), dismissActionModel.getCallback());
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalViewModel.ActionModel
            @NotNull
            public Function0<Unit> getCallback() {
                return this.callback;
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalViewModel.ActionModel
            @NotNull
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (getTitle().hashCode() * 31) + getCallback().hashCode();
            }

            public final void invoke() {
                getCallback().invoke();
            }

            @NotNull
            public String toString() {
                return "DismissActionModel(title=" + getTitle() + ", callback=" + getCallback() + ')';
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006H\u0086\u0002J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel$OtherActionModel;", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel;", NotificationUtils.TITLE_DEFAULT, "", "callback", "Lkotlin/Function0;", "", "Lapptentive/com/android/core/Callback;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getCallback", "()Lkotlin/jvm/functions/Function0;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "invoke", "toString", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class OtherActionModel extends ActionModel {

            @NotNull
            private final Function0<Unit> callback;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OtherActionModel(@NotNull String str, @NotNull Function0<Unit> function0) {
                super(str, function0, null);
                Intrinsics.checkNotNullParameter(str, NotificationUtils.TITLE_DEFAULT);
                Intrinsics.checkNotNullParameter(function0, "callback");
                this.title = str;
                this.callback = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OtherActionModel copy$default(OtherActionModel otherActionModel, String str, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = otherActionModel.getTitle();
                }
                if ((i & 2) != 0) {
                    function0 = otherActionModel.getCallback();
                }
                return otherActionModel.copy(str, function0);
            }

            @NotNull
            public final String component1() {
                return getTitle();
            }

            @NotNull
            public final Function0<Unit> component2() {
                return getCallback();
            }

            @NotNull
            public final OtherActionModel copy(@NotNull String title, @NotNull Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(title, NotificationUtils.TITLE_DEFAULT);
                Intrinsics.checkNotNullParameter(callback, "callback");
                return new OtherActionModel(title, callback);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OtherActionModel)) {
                    return false;
                }
                OtherActionModel otherActionModel = (OtherActionModel) other;
                return Intrinsics.areEqual(getTitle(), otherActionModel.getTitle()) && Intrinsics.areEqual(getCallback(), otherActionModel.getCallback());
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalViewModel.ActionModel
            @NotNull
            public Function0<Unit> getCallback() {
                return this.callback;
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalViewModel.ActionModel
            @NotNull
            public String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (getTitle().hashCode() * 31) + getCallback().hashCode();
            }

            public final void invoke() {
                getCallback().invoke();
            }

            @NotNull
            public String toString() {
                return "OtherActionModel(title=" + getTitle() + ", callback=" + getCallback() + ')';
            }
        }

        public /* synthetic */ ActionModel(String str, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, function0);
        }

        @NotNull
        public Function0<Unit> getCallback() {
            return this.callback;
        }

        @NotNull
        public String getTitle() {
            return this.title;
        }

        private ActionModel(String str, Function0<Unit> function0) {
            this.title = str;
            this.callback = function0;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel$Companion;", "", "()V", "CODE_POINT_CANCEL", "", "CODE_POINT_DISMISS", "CODE_POINT_EVENT", "CODE_POINT_INTERACTION", "DATA_ACTION_ID", "DATA_ACTION_INTERACTION_ID", "DATA_ACTION_LABEL", "DATA_ACTION_POSITION", "MAX_IMAGE_WIDTH", "", "createEventData", "", "action", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "actionPosition", "engagementResult", "Lapptentive/com/android/feedback/EngagementResult;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, Object> createEventData(TextModalModel.Action action, int actionPosition, EngagementResult engagementResult) {
            if (engagementResult == null) {
                return MapsKt.mapOf(new Pair[]{TuplesKt.to(TextModalViewModel.DATA_ACTION_ID, action.getId()), TuplesKt.to(TextModalViewModel.DATA_ACTION_LABEL, action.getLabel()), TuplesKt.to(TextModalViewModel.DATA_ACTION_POSITION, Integer.valueOf(actionPosition))});
            }
            EngagementResult.InteractionShown interactionShown = engagementResult instanceof EngagementResult.InteractionShown ? (EngagementResult.InteractionShown) engagementResult : null;
            return MapsKt.mapOf(new Pair[]{TuplesKt.to(TextModalViewModel.DATA_ACTION_ID, action.getId()), TuplesKt.to(TextModalViewModel.DATA_ACTION_LABEL, action.getLabel()), TuplesKt.to(TextModalViewModel.DATA_ACTION_POSITION, Integer.valueOf(actionPosition)), TuplesKt.to(TextModalViewModel.DATA_ACTION_INTERACTION_ID, interactionShown != null ? interactionShown.getInteractionId() : null)});
        }

        static /* synthetic */ Map createEventData$default(Companion companion, TextModalModel.Action action, int i, EngagementResult engagementResult, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                engagementResult = null;
            }
            return companion.createEventData(action, i, engagementResult);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public TextModalViewModel() throws Exception {
        EngagementContext engagementContext;
        TextModalModel textModalModel;
        g executors;
        ab.e eVarB;
        try {
            engagementContext = ApptentiveKitSDKState.INSTANCE.getEngagementContext();
        } catch (Exception e) {
            fb.d.e(fb.g.a.m(), "Provider is not registered, could not create engagement context", e);
            this.dismissInteraction.postValue(Unit.INSTANCE);
            engagementContext = null;
        }
        this.context = engagementContext;
        try {
            s sVar = (s) l.a.b().get(TextModalModelFactory.class);
            if (sVar == null) {
                throw new p("Provider is not registered: " + TextModalModelFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = sVar.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.textmodal.TextModalModelFactory");
            }
            textModalModel = ((TextModalModelFactory) obj).getTextModalModel();
            this.interaction = textModalModel;
            this.maxHeight = textModalModel.getMaxHeight();
            RichContent richContent = textModalModel.getRichContent();
            this.scaleType = richContent != null ? richContent.getLayout() : null;
            RichContent richContent2 = textModalModel.getRichContent();
            this.scale = richContent2 != null ? Integer.valueOf(richContent2.getScale()) : null;
            HtmlWrapper htmlWrapper = HtmlWrapper.INSTANCE;
            this.title = htmlWrapper.linkifiedHTMLString(textModalModel.getTitle());
            this.message = htmlWrapper.linkifiedHTMLString(textModalModel.getBody());
            RichContent richContent3 = textModalModel.getRichContent();
            this.alternateText = richContent3 != null ? richContent3.getAlternateText() : null;
            List<TextModalModel.Action> actions = textModalModel.getActions();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions, 10));
            final int i = 0;
            for (Object obj2 : actions) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final TextModalModel.Action action = (TextModalModel.Action) obj2;
                arrayList.add(action instanceof TextModalModel.Action.Dismiss ? new ActionModel.DismissActionModel(action.getLabel(), new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel$actions$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m191invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m191invoke() {
                        g executors2;
                        ab.e eVarB2;
                        EngagementContext engagementContext2 = this.this$0.context;
                        if (engagementContext2 != null && (executors2 = engagementContext2.getExecutors()) != null && (eVarB2 = executors2.b()) != null) {
                            eVarB2.a(this.this$0.createActionCallback(action, i));
                        }
                        Function0<Unit> onDismiss = this.this$0.getOnDismiss();
                        if (onDismiss != null) {
                            onDismiss.invoke();
                        }
                    }
                }) : new ActionModel.OtherActionModel(action.getLabel(), new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel$actions$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m192invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m192invoke() {
                        g executors2;
                        ab.e eVarB2;
                        EngagementContext engagementContext2 = this.this$0.context;
                        if (engagementContext2 != null && (executors2 = engagementContext2.getExecutors()) != null && (eVarB2 = executors2.b()) != null) {
                            eVarB2.a(this.this$0.createActionCallback(action, i));
                        }
                        Function0<Unit> onDismiss = this.this$0.getOnDismiss();
                        if (onDismiss != null) {
                            onDismiss.invoke();
                        }
                    }
                }));
                i = i2;
            }
            this.actions = arrayList;
            n<Bitmap> nVar = new n<>();
            this.noteHeaderEvent = nVar;
            this.noteHeaderBitmapStream = nVar;
            EngagementContext engagementContext2 = this.context;
            if (engagementContext2 == null || (executors = engagementContext2.getExecutors()) == null || (eVarB = executors.b()) == null) {
                return;
            }
            eVarB.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.1
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m190invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m190invoke() {
                    String url;
                    RichContent richContent4 = TextModalViewModel.this.interaction.getRichContent();
                    if (richContent4 == null || (url = richContent4.getUrl()) == null) {
                        return;
                    }
                    TextModalViewModel textModalViewModel = TextModalViewModel.this;
                    Bitmap image = PrefetchManager.INSTANCE.getImage(url);
                    if (image != null) {
                        textModalViewModel.isWiderImage = image.getWidth() > 1000;
                        textModalViewModel.noteHeaderEvent.postValue(image);
                    }
                }
            });
        } catch (Exception unused) {
            fb.d.n(fb.g.a.m(), "Error creating ViewModel. Attempting backup.");
            try {
                Object objA = eb.a.a.a(ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().e("APPTENTIVE", "interaction_backup", ""), TextModalInteraction.class);
                if (objA == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.textmodal.TextModalInteraction");
                }
                TextModalInteraction textModalInteraction = (TextModalInteraction) objA;
                String id2 = textModalInteraction.getId();
                String title = textModalInteraction.getTitle();
                String body = textModalInteraction.getBody();
                RichContent richContent4 = textModalInteraction.getRichContent();
                List<Map<String, Object>> actions2 = textModalInteraction.getActions();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions2, 10));
                Iterator<T> it = actions2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new DefaultTextModalActionConverter().convert((Map) it.next()));
                }
                textModalModel = new TextModalModel(id2, title, body, 0, richContent4, arrayList2, 8, null);
            } catch (Exception e2) {
                fb.d.e(fb.g.a.m(), "Error creating ViewModel. Backup failed.", e2);
                throw e2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Function0<Unit> createActionCallback(final TextModalModel.Action action, final int index) throws NoWhenBranchMatchedException {
        if (action instanceof TextModalModel.Action.Dismiss) {
            return new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m193invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m193invoke() {
                    g executors;
                    ab.e eVarB;
                    EngagementContext engagementContext = TextModalViewModel.this.context;
                    if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (eVarB = executors.b()) == null) {
                        return;
                    }
                    final TextModalModel.Action action2 = action;
                    final int i = index;
                    final TextModalViewModel textModalViewModel = TextModalViewModel.this;
                    eVarB.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m194invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m194invoke() {
                            fb.d.h(fb.g.a.m(), "Note dismissed");
                            textModalViewModel.engageCodePoint("dismiss", Companion.createEventData$default(TextModalViewModel.INSTANCE, action2, i, null, 4, null), action2.getId());
                        }
                    });
                }
            };
        }
        if (action instanceof TextModalModel.Action.Invoke) {
            return new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m195invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m195invoke() {
                    g executors;
                    ab.e eVarB;
                    EngagementContext engagementContext = TextModalViewModel.this.context;
                    if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (eVarB = executors.b()) == null) {
                        return;
                    }
                    final TextModalViewModel textModalViewModel = TextModalViewModel.this;
                    final TextModalModel.Action action2 = action;
                    final int i = index;
                    eVarB.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            fb.d.h(fb.g.a.m(), "Note action invoked");
                            textModalViewModel.engageCodePoint(TextModalViewModel.CODE_POINT_INTERACTION, TextModalViewModel.INSTANCE.createEventData(action2, i, textModalViewModel.context.engage(((TextModalModel.Action.Invoke) action2).getInvocations())), action2.getId());
                        }
                    });
                }
            };
        }
        if (action instanceof TextModalModel.Action.Event) {
            return new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m197invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m197invoke() {
                    g executors;
                    ab.e eVarB;
                    EngagementContext engagementContext = TextModalViewModel.this.context;
                    if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (eVarB = executors.b()) == null) {
                        return;
                    }
                    final TextModalViewModel textModalViewModel = TextModalViewModel.this;
                    final TextModalModel.Action action2 = action;
                    final int i = index;
                    eVarB.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m198invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m198invoke() {
                            fb.d.h(fb.g.a.m(), "Note event engaged");
                            textModalViewModel.engageCodePoint(TextModalViewModel.CODE_POINT_EVENT, TextModalViewModel.INSTANCE.createEventData(action2, i, EngagementContext.engage$default(textModalViewModel.context, ((TextModalModel.Action.Event) action2).getEvent(), textModalViewModel.interaction.getId(), null, null, null, null, 60, null)), action2.getId());
                        }
                    });
                }
            };
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void engageCodePoint(String codePoint, Map<String, ? extends Object> data, String actionId) {
        EngagementContext engagementContext = this.context;
        if (engagementContext != null) {
            EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(codePoint, "TextModal"), this.interaction.getId(), data, null, null, actionId != null ? MapsKt.mapOf(TuplesKt.to(this.interaction.getId(), SetsKt.setOf(new InteractionResponse.IdResponse(actionId)))) : null, 24, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void engageCodePoint$default(TextModalViewModel textModalViewModel, String str, Map map, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        textModalViewModel.engageCodePoint(str, map, str2);
    }

    private final float getDeviceDensity(float deviceDensity) {
        return RichPromptsHelperKt.getAdjustedDeviceDensity(deviceDensity);
    }

    @NotNull
    public final List<ActionModel> getActions() {
        return this.actions;
    }

    @Nullable
    public final String getAlternateText() {
        return this.alternateText;
    }

    public final int getAlternateTextGravity() {
        LayoutOptions layoutOptions = this.scaleType;
        if (layoutOptions == null) {
            layoutOptions = LayoutOptions.FULL_WIDTH;
        }
        return RichPromptsHelperKt.getAlternateTextGravity(layoutOptions);
    }

    @NotNull
    public final n<Unit> getDismissInteraction() {
        return this.dismissInteraction;
    }

    @NotNull
    public final ImageView.ScaleType getImageScaleType() {
        boolean z = this.isWiderImage;
        LayoutOptions layoutOptions = this.scaleType;
        if (layoutOptions == null) {
            layoutOptions = LayoutOptions.FULL_WIDTH;
        }
        return RichPromptsHelperKt.getImageScaleTypeFromConfig(z, layoutOptions);
    }

    @NotNull
    public final ViewGroup.LayoutParams getLayoutParams(@NotNull LinearLayout.LayoutParams currentLayoutParams, int imageHeight) {
        Intrinsics.checkNotNullParameter(currentLayoutParams, "currentLayoutParams");
        boolean z = this.isWiderImage;
        LayoutOptions layoutOptions = this.scaleType;
        if (layoutOptions == null) {
            layoutOptions = LayoutOptions.FULL_WIDTH;
        }
        return RichPromptsHelperKt.getLayoutParamsForTheImagePositioning(z, currentLayoutParams, imageHeight, layoutOptions);
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    @Nullable
    public final Spanned getMessage() {
        return this.message;
    }

    public final int getModalHeight(int maxModalHeight, int defaultModalHeight) {
        return RichPromptsHelperKt.getAdjustedModalHeight(maxModalHeight, defaultModalHeight, this.maxHeight);
    }

    @NotNull
    public final m0<Bitmap> getNoteHeaderBitmapStream() {
        return this.noteHeaderBitmapStream;
    }

    @Nullable
    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final int getPadding(float paddingFromDimen) {
        LayoutOptions layoutOptions = this.scaleType;
        if (layoutOptions == null) {
            layoutOptions = LayoutOptions.FULL_WIDTH;
        }
        return RichPromptsHelperKt.getPaddingForTheImagePositioning(paddingFromDimen, layoutOptions);
    }

    public final float getScalingFactor(float deviceDensity) {
        Integer num = this.scale;
        if (num == null) {
            return 1.0f;
        }
        if (num != null && num.intValue() == 0) {
            return 1.0f;
        }
        return this.scale.intValue() / getDeviceDensity(deviceDensity);
    }

    @Nullable
    public final Spanned getTitle() {
        return this.title;
    }

    public final void onCancel() {
        g executors;
        ab.e eVarB;
        EngagementContext engagementContext = this.context;
        if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (eVarB = executors.b()) == null) {
            return;
        }
        eVarB.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.onCancel.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m199invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m199invoke() {
                TextModalViewModel.engageCodePoint$default(TextModalViewModel.this, "cancel", null, null, 6, null);
            }
        });
    }

    public final void setOnDismiss(@Nullable Function0<Unit> function0) {
        this.onDismiss = function0;
    }
}
