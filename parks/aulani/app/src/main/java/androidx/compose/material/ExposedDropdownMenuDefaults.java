package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0007¢\u0006\u0002\u0010\nJë\u0001\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\u000e2\b\b\u0002\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u000e2\b\b\u0002\u0010#\u001a\u00020\u000eH\u0007¢\u0006\u0004\b$\u0010%Jë\u0001\u0010&\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010'\u001a\u00020\u000e2\b\b\u0002\u0010(\u001a\u00020\u000e2\b\b\u0002\u0010)\u001a\u00020\u000e2\b\b\u0002\u0010*\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0019\u001a\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\u000e2\b\b\u0002\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u000e2\b\b\u0002\u0010#\u001a\u00020\u000eH\u0007¢\u0006\u0004\b+\u0010%¨\u0006,"}, d2 = {"Landroidx/compose/material/ExposedDropdownMenuDefaults;", "", "<init>", "()V", "TrailingIcon", "", "expanded", "", "onIconClick", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "textFieldColors", "Landroidx/compose/material/TextFieldColors;", "textColor", "Landroidx/compose/ui/graphics/Color;", "disabledTextColor", "backgroundColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "focusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "textFieldColors-DlUQjxs", "(JJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIII)Landroidx/compose/material/TextFieldColors;", "outlinedTextFieldColors", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "outlinedTextFieldColors-DlUQjxs", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExposedDropdownMenuDefaults {
    public static final int $stable = 0;
    public static final ExposedDropdownMenuDefaults INSTANCE = null;

    public static /* synthetic */ Unit $r8$lambda$6Q_vBg1goXEI9Iutzpip4WvWEHo(ExposedDropdownMenuDefaults r0, boolean r1, Function0 r2, int r3, int r4, Composer r5, int r6) {
        return TrailingIcon$lambda$4(r0, r1, r2, r3, r4, r5, r6);
    }

    /* JADX INFO: renamed from: $r8$lambda$KpOU4m5fwhuW6M-23JOva3cqdzk, reason: not valid java name */
    public static /* synthetic */ Unit m2350$r8$lambda$KpOU4m5fwhuW6M23JOva3cqdzk(SemanticsPropertyReceiver r0) {
        return TrailingIcon$lambda$3$lambda$2(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$N4gAPkL_HKFjV3MUAeBItU6JYFw() {
        return TrailingIcon$lambda$1$lambda$0();
    }

    static {
        INSTANCE = new ExposedDropdownMenuDefaults();
    }

    private static final Unit TrailingIcon$lambda$4(ExposedDropdownMenuDefaults r6, boolean r7, Function0 r8, int r9, int r10, Composer r11, int r12) {
        r6.TrailingIcon(r7, r8, r11, RecomposeScopeImplKt.updateChangedFlags(r9 | 1), r10);
        return Unit.INSTANCE;
    }

    private ExposedDropdownMenuDefaults() {
    }

    private static final Unit TrailingIcon$lambda$1$lambda$0() {
        return Unit.INSTANCE;
    }

    public final void TrailingIcon(final boolean r12, Function0<Unit> r13, Composer r14, final int r15, final int r16) {
        Composer r8 = r14.startRestartGroup(876077373);
        ComposerKt.sourceInformation(r8, "C(TrailingIcon)N(expanded,onIconClick)235@9845L2,240@10231L2,240@10235L209,240@10156L288:ExposedDropdownMenu.kt#jmzs0o");
        if ((r16 & 1) == 0) goto L6;
        int r1 = r15 | 6;
    L13:
        int r3 = r16 & 2;
        if (r3 == 0) goto L17;
        r1 = r1 | 48;
    L24:
        if ((r1 & 19) == 18) goto L26;
        boolean r5 = true;
    L28:
        if (r8.shouldExecute(r5, r1 & 1) == true) goto L30;
        r8.skipToGroupEnd();
        final Function0<Unit> r4 = r13;
    L46:
        ScopeUpdateScope r6 = r8.endRestartGroup();
        if (r6 == null) goto L50;
        r6.updateScope(new ExposedDropdownMenuDefaults$$ExternalSyntheticLambda2(this, r12, r4, r15, r16));
        return;
    L50:
        return;
    L30:
        if (r3 == 0) goto L35;
        ComposerKt.sourceInformationMarkerStart(r8, 96768863, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        Object r7 = r8.rememberedValue();
        if (r7 != Composer.Companion.getEmpty()) goto L34;
        r7 = new ExposedDropdownMenuDefaults$$ExternalSyntheticLambda0();
        r8.updateRememberedValue(r7);
    L34:
        r4 = (Function0) r7;
        ComposerKt.sourceInformationMarkerEnd(r8);
    L37:
        if (ComposerKt.isTraceInProgress() == false) goto L39;
        ComposerKt.traceEventStart(876077373, r1, -1, "androidx.compose.material.ExposedDropdownMenuDefaults.TrailingIcon (ExposedDropdownMenu.kt:235)");
    L39:
        Modifier r0 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r8, 96781215, "CC(remember):ExposedDropdownMenu.kt#9igjgp");
        Object r9 = r8.rememberedValue();
        if (r9 != Composer.Companion.getEmpty()) goto L42;
        r9 = new ExposedDropdownMenuDefaults$$ExternalSyntheticLambda1();
        r8.updateRememberedValue(r9);
    L42:
        ComposerKt.sourceInformationMarkerEnd(r8);
        IconButtonKt.IconButton(r4, SemanticsModifierKt.clearAndSetSemantics(r0, (Function1) r9), false, null, ComposableLambdaKt.rememberComposableLambda(726122713, true, new AnonymousClass3(r12), r8, 54), r8, ((r1 >> 3) & 14) | 24576, 12);
        if (ComposerKt.isTraceInProgress() == false) goto L46;
        ComposerKt.traceEventEnd();
        goto L46
    L35:
        r4 = r13;
        goto L37
    L26:
        r5 = false;
        goto L28
    L17:
        if ((r15 & 48) != 0) goto L24;
        if (r8.changedInstance(r13) == false) goto L21;
        int r10 = 32;
    L22:
        r1 = r1 | r10;
        goto L24
    L21:
        r10 = 16;
        goto L22
    L6:
        if ((r15 & 6) == 0) goto L8;
        r1 = r15;
        goto L13
    L8:
        if (r8.changed(r12) == false) goto L10;
        int r2 = 4;
    L11:
        r1 = r2 | r15;
        goto L13
    L10:
        r2 = 2;
        goto L11
    }

    private static final Unit TrailingIcon$lambda$3$lambda$2(SemanticsPropertyReceiver r0) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: textFieldColors-DlUQjxs, reason: not valid java name */
    public final TextFieldColors m2352textFieldColorsDlUQjxs(long r55, long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, Composer r99, int r100, int r101, int r102, int r103) {
        ComposerKt.sourceInformationMarkerStart(r99, 1208167904, "C(textFieldColors)N(textColor:c#ui.graphics.Color,disabledTextColor:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,cursorColor:c#ui.graphics.Color,errorCursorColor:c#ui.graphics.Color,focusedIndicatorColor:c#ui.graphics.Color,unfocusedIndicatorColor:c#ui.graphics.Color,disabledIndicatorColor:c#ui.graphics.Color,errorIndicatorColor:c#ui.graphics.Color,leadingIconColor:c#ui.graphics.Color,disabledLeadingIconColor:c#ui.graphics.Color,errorLeadingIconColor:c#ui.graphics.Color,trailingIconColor:c#ui.graphics.Color,focusedTrailingIconColor:c#ui.graphics.Color,disabledTrailingIconColor:c#ui.graphics.Color,errorTrailingIconColor:c#ui.graphics.Color,focusedLabelColor:c#ui.graphics.Color,unfocusedLabelColor:c#ui.graphics.Color,disabledLabelColor:c#ui.graphics.Color,errorLabelColor:c#ui.graphics.Color,placeholderColor:c#ui.graphics.Color,disabledPlaceholderColor:c#ui.graphics.Color)292@13137L7,292@13168L7,293@13241L8,295@13311L6,296@13422L6,297@13486L6,298@13553L6,298@13594L4,300@13668L6,303@13868L8,304@13930L6,306@14004L6,307@14151L8,310@14280L6,312@14410L6,312@14451L4,313@14545L8,314@14610L6,315@14673L6,315@14714L4,316@14772L6,316@14807L6,317@14890L8,318@14948L6,319@15010L6,319@15045L6,320@15131L8:ExposedDropdownMenu.kt#jmzs0o");
        if ((r103 & 1) == 0) goto L5;
        CompositionLocal r2 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r99, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r3 = r99.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r99);
        long r6 = ((Color) r3).unbox-impl();
        CompositionLocal r4 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r99, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r5 = r99.consume(r4);
        ComposerKt.sourceInformationMarkerEnd(r99);
        long r7 = Color.copy-wmQWz5c$default(r6, ((Number) r5).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
    L7:
        if ((r103 & 2) == 0) goto L9;
        long r9 = Color.copy-wmQWz5c$default(r7, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r103 & 4) == 0) goto L13;
        long r37 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
    L15:
        if ((r103 & 8) == 0) goto L17;
        long r11 = MaterialTheme.INSTANCE.getColors(r99, 6).m2277getPrimary0d7_KjU();
    L19:
        if ((r103 & 16) == 0) goto L21;
        long r13 = MaterialTheme.INSTANCE.getColors(r99, 6).m2271getError0d7_KjU();
    L23:
        if ((r103 & 32) == 0) goto L25;
        long r15 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L27:
        if ((r103 & 64) == 0) goto L29;
        long r17 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), 0.42f, 0.0f, 0.0f, 0.0f, 14, null);
    L31:
        if ((r103 & 128) == 0) goto L33;
        long r54 = r17;
        long r19 = r54;
        long r21 = Color.copy-wmQWz5c$default(r54, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L35:
        if ((r103 & 256) == 0) goto L37;
        long r18 = MaterialTheme.INSTANCE.getColors(r99, 6).m2271getError0d7_KjU();
    L39:
        if ((r103 & 512) == 0) goto L41;
        long r23 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L43:
        if ((r103 & 1024) == 0) goto L45;
        long r56 = r23;
        long r24 = Color.copy-wmQWz5c$default(r56, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r25 = r56;
    L47:
        if ((r103 & 2048) == 0) goto L49;
        long r27 = r25;
    L51:
        if ((r103 & 4096) == 0) goto L53;
        long r29 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L55:
        if ((r103 & 8192) == 0) goto L57;
        long r31 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L59:
        if ((r103 & 16384) == 0) goto L61;
        long r58 = r29;
        long r210 = Color.copy-wmQWz5c$default(r58, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r33 = r58;
    L63:
        if ((32768 & r103) == 0) goto L65;
        long r35 = MaterialTheme.INSTANCE.getColors(r99, 6).m2271getError0d7_KjU();
    L67:
        if ((65536 & r103) == 0) goto L69;
        long r39 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L71:
        if ((131072 & r103) == 0) goto L73;
        long r41 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getMedium(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L75:
        if ((262144 & r103) == 0) goto L77;
        long r510 = r41;
        long r42 = Color.copy-wmQWz5c$default(r510, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r43 = r510;
    L79:
        if ((524288 & r103) == 0) goto L81;
        long r45 = MaterialTheme.INSTANCE.getColors(r99, 6).m2271getError0d7_KjU();
    L83:
        if ((1048576 & r103) == 0) goto L85;
        long r47 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getMedium(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L87:
        if ((r103 & 2097152) == 0) goto L89;
        long r511 = r47;
        long r49 = Color.copy-wmQWz5c$default(r511, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L91:
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventStart(1208167904, r100, r101, "androidx.compose.material.ExposedDropdownMenuDefaults.textFieldColors (ExposedDropdownMenu.kt:322)");
    L93:
        DefaultTextFieldForExposedDropdownMenusColors r8 = new DefaultTextFieldForExposedDropdownMenusColors(r7, r9, r11, r13, r15, r19, r18, r21, r25, r24, r27, r33, r31, r210, r35, r37, r39, r43, r42, r45, r47, r49, null);
        if (ComposerKt.isTraceInProgress() == false) goto L96;
        ComposerKt.traceEventEnd();
    L96:
        ComposerKt.sourceInformationMarkerEnd(r99);
        return r8;
    L89:
        r49 = r97;
        goto L91
    L85:
        r47 = r95;
        goto L87
    L81:
        r45 = r93;
        goto L83
    L77:
        r43 = r41;
        r42 = r91;
        goto L79
    L73:
        r41 = r89;
        goto L75
    L69:
        r39 = r87;
        goto L71
    L65:
        r35 = r85;
        goto L67
    L61:
        r33 = r29;
        r210 = r83;
        goto L63
    L57:
        r31 = r81;
        goto L59
    L53:
        r29 = r79;
        goto L55
    L49:
        r27 = r77;
        goto L51
    L45:
        r25 = r23;
        r24 = r75;
        goto L47
    L41:
        r23 = r73;
        goto L43
    L37:
        r18 = r71;
        goto L39
    L33:
        r19 = r17;
        r21 = r69;
        goto L35
    L29:
        r17 = r67;
        goto L31
    L25:
        r15 = r65;
        goto L27
    L21:
        r13 = r63;
        goto L23
    L17:
        r11 = r61;
        goto L19
    L13:
        r37 = r59;
        goto L15
    L9:
        r9 = r57;
        goto L11
    L5:
        r7 = r55;
        goto L7
    }

    /* JADX INFO: renamed from: outlinedTextFieldColors-DlUQjxs, reason: not valid java name */
    public final TextFieldColors m2351outlinedTextFieldColorsDlUQjxs(long r55, long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, Composer r99, int r100, int r101, int r102, int r103) {
        ComposerKt.sourceInformationMarkerStart(r99, 1162641182, "C(outlinedTextFieldColors)N(textColor:c#ui.graphics.Color,disabledTextColor:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,cursorColor:c#ui.graphics.Color,errorCursorColor:c#ui.graphics.Color,focusedBorderColor:c#ui.graphics.Color,unfocusedBorderColor:c#ui.graphics.Color,disabledBorderColor:c#ui.graphics.Color,errorBorderColor:c#ui.graphics.Color,leadingIconColor:c#ui.graphics.Color,disabledLeadingIconColor:c#ui.graphics.Color,errorLeadingIconColor:c#ui.graphics.Color,trailingIconColor:c#ui.graphics.Color,focusedTrailingIconColor:c#ui.graphics.Color,disabledTrailingIconColor:c#ui.graphics.Color,errorTrailingIconColor:c#ui.graphics.Color,focusedLabelColor:c#ui.graphics.Color,unfocusedLabelColor:c#ui.graphics.Color,disabledLabelColor:c#ui.graphics.Color,errorLabelColor:c#ui.graphics.Color,placeholderColor:c#ui.graphics.Color,disabledPlaceholderColor:c#ui.graphics.Color)390@19105L7,390@19136L7,391@19209L8,393@19315L6,394@19379L6,395@19443L6,395@19484L4,397@19555L6,397@19598L8,398@19693L8,399@19752L6,401@19826L6,402@19973L8,405@20102L6,407@20232L6,407@20273L4,408@20367L8,409@20432L6,410@20495L6,410@20536L4,411@20594L6,411@20629L6,412@20712L8,413@20770L6,414@20832L6,414@20867L6,415@20953L8:ExposedDropdownMenu.kt#jmzs0o");
        if ((r103 & 1) == 0) goto L5;
        CompositionLocal r2 = ContentColorKt.getLocalContentColor();
        ComposerKt.sourceInformationMarkerStart(r99, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r3 = r99.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r99);
        long r6 = ((Color) r3).unbox-impl();
        CompositionLocal r4 = ContentAlphaKt.getLocalContentAlpha();
        ComposerKt.sourceInformationMarkerStart(r99, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r5 = r99.consume(r4);
        ComposerKt.sourceInformationMarkerEnd(r99);
        long r7 = Color.copy-wmQWz5c$default(r6, ((Number) r5).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
    L7:
        if ((r103 & 2) == 0) goto L9;
        long r9 = Color.copy-wmQWz5c$default(r7, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L11:
        if ((r103 & 4) == 0) goto L13;
        long r37 = Color.Companion.getTransparent-0d7_KjU();
    L15:
        if ((r103 & 8) == 0) goto L17;
        long r11 = MaterialTheme.INSTANCE.getColors(r99, 6).m2277getPrimary0d7_KjU();
    L19:
        if ((r103 & 16) == 0) goto L21;
        long r13 = MaterialTheme.INSTANCE.getColors(r99, 6).m2271getError0d7_KjU();
    L23:
        if ((r103 & 32) == 0) goto L25;
        long r15 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L27:
        if ((r103 & 64) == 0) goto L29;
        long r17 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L31:
        if ((r103 & 128) == 0) goto L33;
        long r54 = r17;
        long r19 = r54;
        long r21 = Color.copy-wmQWz5c$default(r54, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L35:
        if ((r103 & 256) == 0) goto L37;
        long r18 = MaterialTheme.INSTANCE.getColors(r99, 6).m2271getError0d7_KjU();
    L39:
        if ((r103 & 512) == 0) goto L41;
        long r23 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L43:
        if ((r103 & 1024) == 0) goto L45;
        long r56 = r23;
        long r24 = Color.copy-wmQWz5c$default(r56, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r25 = r56;
    L47:
        if ((r103 & 2048) == 0) goto L49;
        long r27 = r25;
    L51:
        if ((r103 & 4096) == 0) goto L53;
        long r29 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
    L55:
        if ((r103 & 8192) == 0) goto L57;
        long r31 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L59:
        if ((r103 & 16384) == 0) goto L61;
        long r58 = r29;
        long r210 = Color.copy-wmQWz5c$default(r58, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r33 = r58;
    L63:
        if ((32768 & r103) == 0) goto L65;
        long r35 = MaterialTheme.INSTANCE.getColors(r99, 6).m2271getError0d7_KjU();
    L67:
        if ((65536 & r103) == 0) goto L69;
        long r39 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2277getPrimary0d7_KjU(), ContentAlpha.INSTANCE.getHigh(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L71:
        if ((131072 & r103) == 0) goto L73;
        long r41 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getMedium(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L75:
        if ((262144 & r103) == 0) goto L77;
        long r510 = r41;
        long r42 = Color.copy-wmQWz5c$default(r510, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
        long r43 = r510;
    L79:
        if ((524288 & r103) == 0) goto L81;
        long r45 = MaterialTheme.INSTANCE.getColors(r99, 6).m2271getError0d7_KjU();
    L83:
        if ((1048576 & r103) == 0) goto L85;
        long r47 = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColors(r99, 6).m2276getOnSurface0d7_KjU(), ContentAlpha.INSTANCE.getMedium(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L87:
        if ((r103 & 2097152) == 0) goto L89;
        long r511 = r47;
        long r49 = Color.copy-wmQWz5c$default(r511, ContentAlpha.INSTANCE.getDisabled(r99, 6), 0.0f, 0.0f, 0.0f, 14, null);
    L91:
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventStart(1162641182, r100, r101, "androidx.compose.material.ExposedDropdownMenuDefaults.outlinedTextFieldColors (ExposedDropdownMenu.kt:417)");
    L93:
        DefaultTextFieldForExposedDropdownMenusColors r8 = new DefaultTextFieldForExposedDropdownMenusColors(r7, r9, r11, r13, r15, r19, r18, r21, r25, r24, r27, r33, r31, r210, r35, r37, r39, r43, r42, r45, r47, r49, null);
        if (ComposerKt.isTraceInProgress() == false) goto L96;
        ComposerKt.traceEventEnd();
    L96:
        ComposerKt.sourceInformationMarkerEnd(r99);
        return r8;
    L89:
        r49 = r97;
        goto L91
    L85:
        r47 = r95;
        goto L87
    L81:
        r45 = r93;
        goto L83
    L77:
        r43 = r41;
        r42 = r91;
        goto L79
    L73:
        r41 = r89;
        goto L75
    L69:
        r39 = r87;
        goto L71
    L65:
        r35 = r85;
        goto L67
    L61:
        r33 = r29;
        r210 = r83;
        goto L63
    L57:
        r31 = r81;
        goto L59
    L53:
        r29 = r79;
        goto L55
    L49:
        r27 = r77;
        goto L51
    L45:
        r25 = r23;
        r24 = r75;
        goto L47
    L41:
        r23 = r73;
        goto L43
    L37:
        r18 = r71;
        goto L39
    L33:
        r19 = r17;
        r21 = r69;
        goto L35
    L29:
        r17 = r67;
        goto L31
    L25:
        r15 = r65;
        goto L27
    L21:
        r13 = r63;
        goto L23
    L17:
        r11 = r61;
        goto L19
    L13:
        r37 = r59;
        goto L15
    L9:
        r9 = r57;
        goto L11
    L5:
        r7 = r55;
        goto L7
    }
}
