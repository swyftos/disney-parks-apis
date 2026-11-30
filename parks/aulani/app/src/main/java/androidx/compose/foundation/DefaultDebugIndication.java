package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DrawModifierNode;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: Indication.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/DefaultDebugIndication;", "Landroidx/compose/foundation/IndicationNodeFactory;", "<init>", "()V", "create", "Landroidx/compose/ui/node/DelegatableNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "hashCode", "", "equals", "", "other", "", "DefaultDebugIndicationInstance", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class DefaultDebugIndication implements IndicationNodeFactory {
    public static final DefaultDebugIndication INSTANCE = null;

    /* JADX INFO: compiled from: Indication.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\f\u0010\r\u001a\u00020\f*\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/DefaultDebugIndication$DefaultDebugIndicationInstance;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "<init>", "(Landroidx/compose/foundation/interaction/InteractionSource;)V", "isPressed", "", "isHovered", "isFocused", "onAttach", "", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class DefaultDebugIndicationInstance extends Modifier.Node implements DrawModifierNode {
        private final InteractionSource interactionSource;
        private boolean isFocused;
        private boolean isHovered;
        private boolean isPressed;

        public static final /* synthetic */ InteractionSource access$getInteractionSource$p(DefaultDebugIndicationInstance r0) {
            return r0.interactionSource;
        }

        public static final /* synthetic */ boolean access$isFocused$p(DefaultDebugIndicationInstance r0) {
            return r0.isFocused;
        }

        public static final /* synthetic */ boolean access$isHovered$p(DefaultDebugIndicationInstance r0) {
            return r0.isHovered;
        }

        public static final /* synthetic */ boolean access$isPressed$p(DefaultDebugIndicationInstance r0) {
            return r0.isPressed;
        }

        public static final /* synthetic */ void access$setFocused$p(DefaultDebugIndicationInstance r0, boolean r1) {
            r0.isFocused = r1;
        }

        public static final /* synthetic */ void access$setHovered$p(DefaultDebugIndicationInstance r0, boolean r1) {
            r0.isHovered = r1;
        }

        public static final /* synthetic */ void access$setPressed$p(DefaultDebugIndicationInstance r0, boolean r1) {
            r0.isPressed = r1;
        }

        public DefaultDebugIndicationInstance(InteractionSource r1) {
            this.interactionSource = r1;
        }

        public void onAttach() {
            BuildersKt.launch$default(getCoroutineScope(), null, null, new DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1(this, null), 3, null);
        }

        public void draw(ContentDrawScope r15) {
            r15.drawContent();
            if (this.isPressed == false) goto L7;
            DrawScope.drawRect-n-J9OG0$default((DrawScope) r15, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0, r15.getSize-NH-jbRc(), 0.0f, null, null, 0, 122, null);
            return;
        L7:
            if (this.isHovered == false) goto L9;
        L12:
            DrawScope.drawRect-n-J9OG0$default((DrawScope) r15, Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0, r15.getSize-NH-jbRc(), 0.0f, null, null, 0, 122, null);
            return;
        L9:
            if (this.isFocused == true) goto L12;
        }
    }

    static {
        INSTANCE = new DefaultDebugIndication();
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public boolean equals(Object r1) {
        if (r1 != this) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public int hashCode() {
        return -1;
    }

    private DefaultDebugIndication() {
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public DelegatableNode create(InteractionSource r1) {
        return new DefaultDebugIndicationInstance(r1);
    }
}
