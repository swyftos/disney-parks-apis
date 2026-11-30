package com.adobe.marketing.mobile.aepcomposeui;

import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UIEvent.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u0005:\u0003\u000b\f\rB\u001b\b\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0002\u0010\bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0003\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "T", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "S", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "", "aepUi", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "(Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;)V", "getAepUi", "()Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", MessagingConstants.Push.TrackingKeys.ACTION_DISMISS, "Display", "Interact", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Dismiss;", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Display;", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Interact;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class UIEvent<T extends AepUITemplate, S extends AepCardUIState> {
    public static final int $stable = 8;
    private final AepUI<T, S> aepUi;

    public /* synthetic */ UIEvent(AepUI aepUI, DefaultConstructorMarker defaultConstructorMarker) {
        this(aepUI);
    }

    private UIEvent(AepUI<T, S> aepUI) {
        this.aepUi = aepUI;
    }

    public AepUI<T, S> getAepUi() {
        return this.aepUi;
    }

    /* JADX INFO: compiled from: UIEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u0002*\b\b\u0003\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0019\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007HÆ\u0003J+\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Display;", "T", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "S", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "aepUi", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "(Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;)V", "getAepUi", "()Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Display<T extends AepUITemplate, S extends AepCardUIState> extends UIEvent<T, S> {
        public static final int $stable = 8;
        private final AepUI<T, S> aepUi;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Display copy$default(Display display, AepUI aepUI, int i, Object obj) {
            if ((i & 1) != 0) {
                aepUI = display.aepUi;
            }
            return display.copy(aepUI);
        }

        public final AepUI<T, S> component1() {
            return this.aepUi;
        }

        public final Display<T, S> copy(AepUI<T, S> aepUi) {
            Intrinsics.checkNotNullParameter(aepUi, "aepUi");
            return new Display<>(aepUi);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Display) && Intrinsics.areEqual(this.aepUi, ((Display) other).aepUi);
        }

        public int hashCode() {
            return this.aepUi.hashCode();
        }

        public String toString() {
            return "Display(aepUi=" + this.aepUi + ')';
        }

        @Override // com.adobe.marketing.mobile.aepcomposeui.UIEvent
        public AepUI<T, S> getAepUi() {
            return this.aepUi;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Display(AepUI<T, S> aepUI) {
            super(aepUI, null);
            Intrinsics.checkNotNullParameter(aepUI, "aepUi");
            this.aepUi = aepUI;
        }
    }

    /* JADX INFO: compiled from: UIEvent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u0002*\b\b\u0003\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B!\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007HÆ\u0003J\t\u0010\u0010\u001a\u00020\tHÆ\u0003J5\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Interact;", "T", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "S", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "aepUi", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "action", "Lcom/adobe/marketing/mobile/aepcomposeui/UIAction;", "(Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;Lcom/adobe/marketing/mobile/aepcomposeui/UIAction;)V", "getAction", "()Lcom/adobe/marketing/mobile/aepcomposeui/UIAction;", "getAepUi", "()Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Interact<T extends AepUITemplate, S extends AepCardUIState> extends UIEvent<T, S> {
        public static final int $stable = 8;
        private final UIAction action;
        private final AepUI<T, S> aepUi;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Interact copy$default(Interact interact, AepUI aepUI, UIAction uIAction, int i, Object obj) {
            if ((i & 1) != 0) {
                aepUI = interact.aepUi;
            }
            if ((i & 2) != 0) {
                uIAction = interact.action;
            }
            return interact.copy(aepUI, uIAction);
        }

        public final AepUI<T, S> component1() {
            return this.aepUi;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UIAction getAction() {
            return this.action;
        }

        public final Interact<T, S> copy(AepUI<T, S> aepUi, UIAction action) {
            Intrinsics.checkNotNullParameter(aepUi, "aepUi");
            Intrinsics.checkNotNullParameter(action, "action");
            return new Interact<>(aepUi, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Interact)) {
                return false;
            }
            Interact interact = (Interact) other;
            return Intrinsics.areEqual(this.aepUi, interact.aepUi) && Intrinsics.areEqual(this.action, interact.action);
        }

        public int hashCode() {
            return (this.aepUi.hashCode() * 31) + this.action.hashCode();
        }

        public String toString() {
            return "Interact(aepUi=" + this.aepUi + ", action=" + this.action + ')';
        }

        @Override // com.adobe.marketing.mobile.aepcomposeui.UIEvent
        public AepUI<T, S> getAepUi() {
            return this.aepUi;
        }

        public final UIAction getAction() {
            return this.action;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Interact(AepUI<T, S> aepUI, UIAction uIAction) {
            super(aepUI, null);
            Intrinsics.checkNotNullParameter(aepUI, "aepUi");
            Intrinsics.checkNotNullParameter(uIAction, "action");
            this.aepUi = aepUI;
            this.action = uIAction;
        }
    }

    /* JADX INFO: compiled from: UIEvent.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u0002*\b\b\u0003\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0019\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007HÆ\u0003J+\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent$Dismiss;", "T", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "S", "Lcom/adobe/marketing/mobile/aepcomposeui/state/AepCardUIState;", "Lcom/adobe/marketing/mobile/aepcomposeui/UIEvent;", "aepUi", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "(Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;)V", "getAepUi", "()Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Dismiss<T extends AepUITemplate, S extends AepCardUIState> extends UIEvent<T, S> {
        public static final int $stable = 8;
        private final AepUI<T, S> aepUi;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Dismiss copy$default(Dismiss dismiss, AepUI aepUI, int i, Object obj) {
            if ((i & 1) != 0) {
                aepUI = dismiss.aepUi;
            }
            return dismiss.copy(aepUI);
        }

        public final AepUI<T, S> component1() {
            return this.aepUi;
        }

        public final Dismiss<T, S> copy(AepUI<T, S> aepUi) {
            Intrinsics.checkNotNullParameter(aepUi, "aepUi");
            return new Dismiss<>(aepUi);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Dismiss) && Intrinsics.areEqual(this.aepUi, ((Dismiss) other).aepUi);
        }

        public int hashCode() {
            return this.aepUi.hashCode();
        }

        public String toString() {
            return "Dismiss(aepUi=" + this.aepUi + ')';
        }

        @Override // com.adobe.marketing.mobile.aepcomposeui.UIEvent
        public AepUI<T, S> getAepUi() {
            return this.aepUi;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Dismiss(AepUI<T, S> aepUI) {
            super(aepUI, null);
            Intrinsics.checkNotNullParameter(aepUI, "aepUi");
            this.aepUi = aepUI;
        }
    }
}
