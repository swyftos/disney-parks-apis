package androidx.compose.foundation.lazy;

import androidx.autofill.HintConstants;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: LazyDsl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a©\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042%\b\n\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00062%\b\n\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000623\b\u0004\u0010\f\u001a-\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0086\b¢\u0006\u0002\u0010\u0011\u001a\u0082\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042%\b\n\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u000623\b\u0004\u0010\f\u001a-\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0087\b¢\u0006\u0002\u0010\u0012\u001aè\u0001\u0010\u0013\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042:\b\n\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\r2:\b\u0006\u0010\u000b\u001a4\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\r2H\b\u0004\u0010\f\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0086\b¢\u0006\u0002\u0010\u0017\u001a¬\u0001\u0010\u0013\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042:\b\n\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\r2H\b\u0004\u0010\f\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0087\b¢\u0006\u0002\u0010\u0018\u001a©\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00192%\b\n\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00062%\b\n\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000623\b\u0004\u0010\f\u001a-\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0086\b¢\u0006\u0002\u0010\u001a\u001a\u0082\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00192%\b\n\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u000623\b\u0004\u0010\f\u001a-\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0087\b¢\u0006\u0002\u0010\u001b\u001aè\u0001\u0010\u0013\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00192:\b\n\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\r2:\b\u0006\u0010\u000b\u001a4\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\r2H\b\u0004\u0010\f\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0086\b¢\u0006\u0002\u0010\u001c\u001a¬\u0001\u0010\u0013\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00192:\b\n\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\r2H\b\u0004\u0010\f\u001aB\u0012\u0004\u0012\u00020\u000e\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0087\b¢\u0006\u0002\u0010\u001d\u001a\u0082\u0001\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020&2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u00101\u001a\u0082\u0001\u00102\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020&2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u00107\u001av\u00102\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020&2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u00108\u001al\u00102\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u0010+\u001a\u00020,2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u00109\u001av\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020&2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010:\u001al\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010;¨\u0006<"}, d2 = {"items", "", "T", "Landroidx/compose/foundation/lazy/LazyListScope;", "", "key", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "item", "", "contentType", "itemContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/LazyItemScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "itemsIndexed", "", "index", "Lkotlin/Function3;", "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "", "(Landroidx/compose/foundation/lazy/LazyListScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "LazyRow", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "content", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "LazyColumn", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyDslKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$1, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass1 implements Function1 {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        public AnonymousClass1() {
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final Void m1159invoke(T r1) {
            return null;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return m1159invoke(r1);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$2, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass2 implements Function1<Integer, Object> {
        final /* synthetic */ List<T> $items;
        final /* synthetic */ Function1<T, Object> $key;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super T, ? extends Object> r1, List<? extends T> r2) {
            this.$key = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r2) {
            return this.$key.invoke(this.$items.get(r2));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$3, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass3 implements Function1<Integer, Object> {
        final /* synthetic */ Function1<T, Object> $contentType;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function1<? super T, ? extends Object> r1, List<? extends T> r2) {
            this.$contentType = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r2) {
            return this.$contentType.invoke(this.$items.get(r2));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$4, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass4 implements Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function4<LazyItemScope, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(Function4<? super LazyItemScope, ? super T, ? super Composer, ? super Integer, Unit> r1, List<? extends T> r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope r4, int r5, Composer r6, int r7) {
            ComposerKt.sourceInformation(r6, "CN(it)178@8834L22:LazyDsl.kt#428nma");
            if ((r7 & 6) == 0) goto L5;
            int r0 = r7;
        L11:
            if ((r7 & 48) != 0) goto L18;
            if (r6.changed(r5) == false) goto L15;
            int r8 = 32;
        L16:
            r0 = r0 | r8;
            goto L18
        L15:
            r8 = 16;
        L18:
            if ((r0 & 147) == 146) goto L20;
            boolean r9 = true;
        L22:
            if (r6.shouldExecute(r9, r0 & 1) == true) goto L24;
            r6.skipToGroupEnd();
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L26;
            ComposerKt.traceEventStart(802480018, r0, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
        L26:
            this.$itemContent.invoke(r4, this.$items.get(r5), r6, Integer.valueOf(r0 & 14));
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L20:
            r9 = false;
            goto L22
        L5:
            if (r6.changed(r4) == false) goto L7;
            int r1 = 4;
        L8:
            r0 = r1 | r7;
            goto L11
        L7:
            r1 = 2;
            goto L8
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$5, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass5 implements Function1 {
        public static final AnonymousClass5 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass5();
        }

        public AnonymousClass5() {
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final Void m1160invoke(T r1) {
            return null;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return m1160invoke(r1);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$6, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass6 implements Function1<Integer, Object> {
        final /* synthetic */ T[] $items;
        final /* synthetic */ Function1<T, Object> $key;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass6(Function1<? super T, ? extends Object> r1, T[] r2) {
            this.$key = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r2) {
            return this.$key.invoke(this.$items[r2]);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$7, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass7 implements Function1<Integer, Object> {
        final /* synthetic */ Function1<T, Object> $contentType;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass7(Function1<? super T, ? extends Object> r1, T[] r2) {
            this.$contentType = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r2) {
            return this.$contentType.invoke(this.$items[r2]);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$items$8, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass8 implements Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function4<LazyItemScope, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass8(Function4<? super LazyItemScope, ? super T, ? super Composer, ? super Integer, Unit> r1, T[] r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope r4, int r5, Composer r6, int r7) {
            ComposerKt.sourceInformation(r6, "CN(it)250@12434L22:LazyDsl.kt#428nma");
            if ((r7 & 6) == 0) goto L5;
            int r0 = r7;
        L11:
            if ((r7 & 48) != 0) goto L18;
            if (r6.changed(r5) == false) goto L15;
            int r8 = 32;
        L16:
            r0 = r0 | r8;
            goto L18
        L15:
            r8 = 16;
        L18:
            if ((r0 & 147) == 146) goto L20;
            boolean r9 = true;
        L22:
            if (r6.shouldExecute(r9, r0 & 1) == true) goto L24;
            r6.skipToGroupEnd();
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L26;
            ComposerKt.traceEventStart(-1781742563, r0, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:250)");
        L26:
            this.$itemContent.invoke(r4, this.$items[r5], r6, Integer.valueOf(r0 & 14));
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L20:
            r9 = false;
            goto L22
        L5:
            if (r6.changed(r4) == false) goto L7;
            int r1 = 4;
        L8:
            r0 = r1 | r7;
            goto L11
        L7:
            r1 = 2;
            goto L8
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01502 implements Function1<Integer, Object> {
        final /* synthetic */ List<T> $items;
        final /* synthetic */ Function2<Integer, T, Object> $key;

        /* JADX WARN: Multi-variable type inference failed */
        public C01502(Function2<? super Integer, ? super T, ? extends Object> r1, List<? extends T> r2) {
            this.$key = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r3) {
            return this.$key.invoke(Integer.valueOf(r3), this.$items.get(r3));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01513 implements Function1<Integer, Object> {
        final /* synthetic */ Function2<Integer, T, Object> $contentType;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01513(Function2<? super Integer, ? super T, ? extends Object> r1, List<? extends T> r2) {
            this.$contentType = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r3) {
            return this.$contentType.invoke(Integer.valueOf(r3), this.$items.get(r3));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01524 implements Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function5<LazyItemScope, Integer, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ List<T> $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01524(Function5<? super LazyItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r1, List<? extends T> r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope r10, int r11, Composer r12, int r13) {
            ComposerKt.sourceInformation(r12, "CN(it)214@10668L26:LazyDsl.kt#428nma");
            if ((r13 & 6) == 0) goto L5;
            int r0 = r13;
        L11:
            if ((r13 & 48) != 0) goto L18;
            if (r12.changed(r11) == false) goto L15;
            int r14 = 32;
        L16:
            r0 = r0 | r14;
            goto L18
        L15:
            r14 = 16;
        L18:
            if ((r0 & 147) == 146) goto L20;
            boolean r15 = true;
        L22:
            if (r12.shouldExecute(r15, r0 & 1) == true) goto L24;
            r12.skipToGroupEnd();
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L26;
            ComposerKt.traceEventStart(2039820996, r0, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
        L26:
            this.$itemContent.invoke(r10, Integer.valueOf(r11), this.$items.get(r11), r12, Integer.valueOf(r0 & 126));
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L20:
            r15 = false;
            goto L22
        L5:
            if (r12.changed(r10) == false) goto L7;
            int r1 = 4;
        L8:
            r0 = r1 | r13;
            goto L11
        L7:
            r1 = 2;
            goto L8
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01546 implements Function1<Integer, Object> {
        final /* synthetic */ T[] $items;
        final /* synthetic */ Function2<Integer, T, Object> $key;

        /* JADX WARN: Multi-variable type inference failed */
        public C01546(Function2<? super Integer, ? super T, ? extends Object> r1, T[] r2) {
            this.$key = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r3) {
            return this.$key.invoke(Integer.valueOf(r3), this.$items[r3]);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$7, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01557 implements Function1<Integer, Object> {
        final /* synthetic */ Function2<Integer, T, Object> $contentType;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01557(Function2<? super Integer, ? super T, ? extends Object> r1, T[] r2) {
            this.$contentType = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1) {
            return invoke(((Number) r1).intValue());
        }

        public final Object invoke(int r3) {
            return this.$contentType.invoke(Integer.valueOf(r3), this.$items[r3]);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$8, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class C01568 implements Function4<LazyItemScope, Integer, Composer, Integer, Unit> {
        final /* synthetic */ Function5<LazyItemScope, Integer, T, Composer, Integer, Unit> $itemContent;
        final /* synthetic */ T[] $items;

        /* JADX WARN: Multi-variable type inference failed */
        public C01568(Function5<? super LazyItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r1, T[] r2) {
            this.$itemContent = r1;
            this.$items = r2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3, Object r4) {
            invoke((LazyItemScope) r1, ((Number) r2).intValue(), (Composer) r3, ((Number) r4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope r10, int r11, Composer r12, int r13) {
            ComposerKt.sourceInformation(r12, "CN(it)286@14273L26:LazyDsl.kt#428nma");
            if ((r13 & 6) == 0) goto L5;
            int r0 = r13;
        L11:
            if ((r13 & 48) != 0) goto L18;
            if (r12.changed(r11) == false) goto L15;
            int r14 = 32;
        L16:
            r0 = r0 | r14;
            goto L18
        L15:
            r14 = 16;
        L18:
            if ((r0 & 147) == 146) goto L20;
            boolean r15 = true;
        L22:
            if (r12.shouldExecute(r15, r0 & 1) == true) goto L24;
            r12.skipToGroupEnd();
            return;
        L24:
            if (ComposerKt.isTraceInProgress() == false) goto L26;
            ComposerKt.traceEventStart(1763000017, r0, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:286)");
        L26:
            this.$itemContent.invoke(r10, Integer.valueOf(r11), this.$items[r11], r12, Integer.valueOf(r0 & 126));
            if (ComposerKt.isTraceInProgress() == false) goto L32;
            ComposerKt.traceEventEnd();
            return;
        L32:
            return;
        L20:
            r15 = false;
            goto L22
        L5:
            if (r12.changed(r10) == false) goto L7;
            int r1 = 4;
        L8:
            r0 = r1 | r13;
            goto L11
        L7:
            r1 = 2;
            goto L8
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$3gCjN-Y4A_3h60FcXX34bscuj5w, reason: not valid java name */
    public static /* synthetic */ Unit m1156$r8$lambda$3gCjNY4A_3h60FcXX34bscuj5w(Modifier r0, LazyListState r1, PaddingValues r2, boolean r3, Arrangement.Vertical r4, Alignment.Horizontal r5, FlingBehavior r6, Function1 r7, int r8, int r9, Composer r10, int r11) {
        return LazyColumn$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    public static /* synthetic */ Unit $r8$lambda$424AAOkDlb8GSy40Q8BvYySKk80(Modifier r0, LazyListState r1, PaddingValues r2, boolean r3, Arrangement.Horizontal r4, Alignment.Vertical r5, FlingBehavior r6, boolean r7, Function1 r8, int r9, int r10, Composer r11, int r12) {
        return LazyRow$lambda$4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ Unit $r8$lambda$JDaJnWd5sBLTh2i384gcPtKoZS8(Modifier r0, LazyListState r1, PaddingValues r2, boolean r3, Arrangement.Vertical r4, Alignment.Horizontal r5, FlingBehavior r6, boolean r7, Function1 r8, int r9, int r10, Composer r11, int r12) {
        return LazyColumn$lambda$2(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    /* JADX INFO: renamed from: $r8$lambda$RYZwbKv1F7TFh-oOAUwmTR74nwQ, reason: not valid java name */
    public static /* synthetic */ Unit m1157$r8$lambda$RYZwbKv1F7TFhoOAUwmTR74nwQ(Modifier r0, LazyListState r1, PaddingValues r2, boolean r3, Arrangement.Vertical r4, Alignment.Horizontal r5, FlingBehavior r6, boolean r7, OverscrollEffect r8, Function1 r9, int r10, int r11, Composer r12, int r13) {
        return LazyColumn$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ Unit $r8$lambda$VaQb0uxURS0mtlfGSCLXe4C975M(Modifier r0, LazyListState r1, PaddingValues r2, boolean r3, Arrangement.Horizontal r4, Alignment.Vertical r5, FlingBehavior r6, Function1 r7, int r8, int r9, Composer r10, int r11) {
        return LazyRow$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11);
    }

    /* JADX INFO: renamed from: $r8$lambda$ySxNyrMRESRX0ZM8XAGqtzWIA-s, reason: not valid java name */
    public static /* synthetic */ Unit m1158$r8$lambda$ySxNyrMRESRX0ZM8XAGqtzWIAs(Modifier r0, LazyListState r1, PaddingValues r2, boolean r3, Arrangement.Horizontal r4, Alignment.Vertical r5, FlingBehavior r6, boolean r7, OverscrollEffect r8, Function1 r9, int r10, int r11, Composer r12, int r13) {
        return LazyRow$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    private static final Unit LazyColumn$lambda$1(Modifier r14, LazyListState r15, PaddingValues r16, boolean r17, Arrangement.Vertical r18, Alignment.Horizontal r19, FlingBehavior r20, boolean r21, OverscrollEffect r22, Function1 r23, int r24, int r25, Composer r26, int r27) {
        LazyColumn(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit LazyColumn$lambda$2(Modifier r13, LazyListState r14, PaddingValues r15, boolean r16, Arrangement.Vertical r17, Alignment.Horizontal r18, FlingBehavior r19, boolean r20, Function1 r21, int r22, int r23, Composer r24, int r25) {
        LazyColumn(r13, r14, r15, r16, r17, r18, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit LazyColumn$lambda$3(Modifier r12, LazyListState r13, PaddingValues r14, boolean r15, Arrangement.Vertical r16, Alignment.Horizontal r17, FlingBehavior r18, Function1 r19, int r20, int r21, Composer r22, int r23) {
        LazyColumn(r12, r13, r14, r15, r16, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    private static final Unit LazyRow$lambda$0(Modifier r14, LazyListState r15, PaddingValues r16, boolean r17, Arrangement.Horizontal r18, Alignment.Vertical r19, FlingBehavior r20, boolean r21, OverscrollEffect r22, Function1 r23, int r24, int r25, Composer r26, int r27) {
        LazyRow(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r26, RecomposeScopeImplKt.updateChangedFlags(r24 | 1), r25);
        return Unit.INSTANCE;
    }

    private static final Unit LazyRow$lambda$4(Modifier r13, LazyListState r14, PaddingValues r15, boolean r16, Arrangement.Horizontal r17, Alignment.Vertical r18, FlingBehavior r19, boolean r20, Function1 r21, int r22, int r23, Composer r24, int r25) {
        LazyRow(r13, r14, r15, r16, r17, r18, r19, r20, r21, r24, RecomposeScopeImplKt.updateChangedFlags(r22 | 1), r23);
        return Unit.INSTANCE;
    }

    private static final Unit LazyRow$lambda$5(Modifier r12, LazyListState r13, PaddingValues r14, boolean r15, Arrangement.Horizontal r16, Alignment.Vertical r17, FlingBehavior r18, Function1 r19, int r20, int r21, Composer r22, int r23) {
        LazyRow(r12, r13, r14, r15, r16, r17, r18, r19, r22, RecomposeScopeImplKt.updateChangedFlags(r20 | 1), r21);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void items$default(LazyListScope r1, List r2, Function1 r3, AnonymousClass1 r4, Function4 r5, int r6, Object r7) {
        AnonymousClass2 r0 = null;
        if ((r6 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r4 = AnonymousClass1.INSTANCE;
    L8:
        int r8 = r2.size();
        if (r3 == null) goto L11;
        r0 = new AnonymousClass2(r3, r2);
    L11:
        r1.items(r8, r0, new AnonymousClass3(r4, r2), (Function4) ComposableLambdaKt.composableLambdaInstance(802480018, true, new AnonymousClass4(r5, r2)));
    }

    public static final <T> void items(LazyListScope r2, List<? extends T> r3, Function1<? super T, ? extends Object> r4, Function1<? super T, ? extends Object> r5, Function4<? super LazyItemScope, ? super T, ? super Composer, ? super Integer, Unit> r6) {
        int r0 = r3.size();
        if (r4 == null) goto L5;
        AnonymousClass2 r1 = new AnonymousClass2(r4, r3);
    L6:
        r2.items(r0, r1, new AnonymousClass3(r5, r3), (Function4) ComposableLambdaKt.composableLambdaInstance(802480018, true, new AnonymousClass4(r6, r3)));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void itemsIndexed$default(LazyListScope r1, List r2, Function2 r3, C01491 r4, Function5 r5, int r6, Object r7) {
        C01502 r0 = null;
        if ((r6 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r4 = C01491.INSTANCE;
    L8:
        int r8 = r2.size();
        if (r3 == null) goto L11;
        r0 = new C01502(r3, r2);
    L11:
        r1.items(r8, r0, new C01513(r4, r2), (Function4) ComposableLambdaKt.composableLambdaInstance(2039820996, true, new C01524(r5, r2)));
    }

    public static final <T> void itemsIndexed(LazyListScope r2, List<? extends T> r3, Function2<? super Integer, ? super T, ? extends Object> r4, Function2<? super Integer, ? super T, ? extends Object> r5, Function5<? super LazyItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r6) {
        int r0 = r3.size();
        if (r4 == null) goto L5;
        C01502 r1 = new C01502(r4, r3);
    L6:
        r2.items(r0, r1, new C01513(r5, r3), (Function4) ComposableLambdaKt.composableLambdaInstance(2039820996, true, new C01524(r6, r3)));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void items$default(LazyListScope r1, Object[] r2, Function1 r3, AnonymousClass5 r4, Function4 r5, int r6, Object r7) {
        AnonymousClass6 r0 = null;
        if ((r6 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r4 = AnonymousClass5.INSTANCE;
    L8:
        int r8 = r2.length;
        if (r3 == null) goto L11;
        r0 = new AnonymousClass6(r3, r2);
    L11:
        r1.items(r8, r0, new AnonymousClass7(r4, r2), (Function4) ComposableLambdaKt.composableLambdaInstance(-1781742563, true, new AnonymousClass8(r5, r2)));
    }

    public static final <T> void items(LazyListScope r2, T[] r3, Function1<? super T, ? extends Object> r4, Function1<? super T, ? extends Object> r5, Function4<? super LazyItemScope, ? super T, ? super Composer, ? super Integer, Unit> r6) {
        int r0 = r3.length;
        if (r4 == null) goto L5;
        AnonymousClass6 r1 = new AnonymousClass6(r4, r3);
    L6:
        r2.items(r0, r1, new AnonymousClass7(r5, r3), (Function4) ComposableLambdaKt.composableLambdaInstance(-1781742563, true, new AnonymousClass8(r6, r3)));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void itemsIndexed$default(LazyListScope r1, Object[] r2, Function2 r3, C01535 r4, Function5 r5, int r6, Object r7) {
        C01546 r0 = null;
        if ((r6 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r6 & 4) == 0) goto L8;
        r4 = C01535.INSTANCE;
    L8:
        int r8 = r2.length;
        if (r3 == null) goto L11;
        r0 = new C01546(r3, r2);
    L11:
        r1.items(r8, r0, new C01557(r4, r2), (Function4) ComposableLambdaKt.composableLambdaInstance(1763000017, true, new C01568(r5, r2)));
    }

    public static final <T> void itemsIndexed(LazyListScope r2, T[] r3, Function2<? super Integer, ? super T, ? extends Object> r4, Function2<? super Integer, ? super T, ? extends Object> r5, Function5<? super LazyItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r6) {
        int r0 = r3.length;
        if (r4 == null) goto L5;
        C01546 r1 = new C01546(r4, r3);
    L6:
        r2.items(r0, r1, new C01557(r5, r3), (Function4) ComposableLambdaKt.composableLambdaInstance(1763000017, true, new C01568(r6, r3)));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static final void LazyRow(Modifier r31, LazyListState r32, PaddingValues r33, boolean r34, Arrangement.Horizontal r35, Alignment.Vertical r36, FlingBehavior r37, boolean r38, OverscrollEffect r39, final Function1<? super LazyListScope, Unit> r40, Composer r41, final int r42, final int r43) {
        Composer r1 = r41.startRestartGroup(-1884325601);
        ComposerKt.sourceInformation(r1, "C(LazyRow)N(modifier,state,contentPadding,reverseLayout,horizontalArrangement,verticalAlignment,flingBehavior,userScrollEnabled,overscrollEffect,content)340@17489L435:LazyDsl.kt#428nma");
        int r2 = r43 & 1;
        if (r2 == 0) goto L6;
        int r4 = r42 | 6;
    L14:
        if ((r42 & 48) == 0) goto L16;
        LazyListState r5 = r32;
    L24:
        int r6 = r43 & 4;
        if (r6 == 0) goto L28;
        r4 = r4 | 384;
    L34:
        PaddingValues r7 = r33;
    L35:
        int r8 = r43 & 8;
        if (r8 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        boolean r9 = r34;
    L47:
        if ((r42 & 24576) == 0) goto L49;
        Arrangement.Horizontal r10 = r35;
    L57:
        int r13 = r43 & 32;
        if (r13 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        Alignment.Vertical r14 = r36;
    L69:
        if ((1572864 & r42) == 0) goto L71;
        FlingBehavior r15 = r37;
    L79:
        int r0 = r43 & 128;
        if (r0 == 0) goto L83;
        r4 = r4 | 12582912;
    L91:
        if ((r42 & 100663296) != 0) goto L102;
        if ((r43 & 256) != 0) goto L98;
        if (r1.changed(r39) == false) goto L98;
        int r18 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L99:
        r4 = r4 | r18;
    L98:
        r18 = 33554432;
    L102:
        if ((r43 & 512) == 0) goto L105;
        r4 = r4 | 805306368;
    L112:
        boolean r19 = true;
        if ((r4 & 306783379) == 306783378) goto L115;
        boolean r3 = true;
    L117:
        if (r1.shouldExecute(r3, r4 & 1) == false) goto L177;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "329@16965L23,335@17316L15,337@17414L26");
        if ((r42 & 1) != 0) goto L121;
    L136:
        if (r2 == 0) goto L138;
        Modifier r11 = (Modifier) Modifier.Companion;
    L140:
        if ((r43 & 2) == 0) goto L142;
        r5 = LazyListStateKt.rememberLazyListState(0, 0, r1, 0, 3);
        r4 = r4 & (-113);
    L142:
        if (r6 == 0) goto L144;
        PaddingValues r12 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L145:
        if (r8 == 0) goto L148;
        r9 = false;
    L148:
        if ((r43 & 16) == 0) goto L154;
        Arrangement r16 = Arrangement.INSTANCE;
        if (r9 == true) goto L152;
        Arrangement.Horizontal r17 = r16.getStart();
    L153:
        r4 = r4 & (-57345);
    L155:
        if (r13 == 0) goto L157;
        Alignment.Vertical r20 = Alignment.Companion.getTop();
    L159:
        if ((r43 & 64) == 0) goto L161;
        FlingBehavior r110 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        r4 = r4 & (-3670017);
    L162:
        if (r0 != 0) goto L166;
        r19 = r38;
    L166:
        if ((r43 & 256) == 0) goto L168;
        r4 = r4 & (-234881025);
        OverscrollEffect r21 = OverscrollKt.rememberOverscrollEffect(r1, 0);
    L169:
        LazyListState r111 = r5;
        PaddingValues r112 = r12;
        Arrangement.Horizontal r25 = r17;
        Alignment.Vertical r24 = r20;
        boolean r113 = r9;
        boolean r114 = r19;
        int r22 = -1884325601;
        FlingBehavior r115 = r110;
    L170:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L173;
        ComposerKt.traceEventStart(r22, r4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:339)");
    L173:
        int r23 = r4 >> 3;
        Composer r27 = r1;
        LazyListKt.LazyList(r11, r111, r112, r113, false, r115, r114, r21, 0, null, null, r24, r25, r40, r27, (((((((r4 & 14) | 24576) | (r4 & 112)) | (r4 & 896)) | (r4 & 7168)) | (458752 & r23)) | (3670016 & r23)) | (r23 & 29360128), (((r4 >> 12) & 112) | ((r4 >> 6) & 896)) | ((r4 >> 18) & 7168), 1792);
        if (ComposerKt.isTraceInProgress() == false) goto L176;
        ComposerKt.traceEventEnd();
    L176:
        final Modifier r26 = r11;
        final LazyListState r28 = r111;
        final PaddingValues r29 = r112;
        final boolean r30 = r113;
        final FlingBehavior r44 = r115;
        final boolean r45 = r114;
        final OverscrollEffect r46 = r21;
        final Alignment.Vertical r47 = r24;
        final Arrangement.Horizontal r48 = r25;
    L178:
        ScopeUpdateScope r116 = r27.endRestartGroup();
        if (r116 == null) goto L182;
        r116.updateScope(new LazyDslKt$$ExternalSyntheticLambda2(r26, r28, r29, r30, r48, r47, r44, r45, r46, r40, r42, r43));
        return;
    L182:
        return;
    L168:
        r21 = r39;
        goto L169
    L161:
        r110 = r15;
        goto L162
    L157:
        r20 = r14;
        goto L159
    L152:
        r17 = r16.getEnd();
        goto L153
    L154:
        r17 = r10;
        goto L155
    L144:
        r12 = r7;
        goto L145
    L138:
        r11 = r31;
        goto L140
    L121:
        if (r1.getDefaultsInvalid() == true) goto L136;
        r1.skipToGroupEnd();
        if ((r43 & 2) == 0) goto L127;
        r4 = r4 & (-113);
    L127:
        if ((r43 & 16) == 0) goto L130;
        r4 = r4 & (-57345);
    L130:
        if ((r43 & 64) == 0) goto L133;
        r4 = r4 & (-3670017);
    L133:
        if ((r43 & 256) == 0) goto L135;
        r4 = r4 & (-234881025);
    L135:
        r11 = r31;
        r114 = r38;
        r21 = r39;
        r113 = r9;
        r25 = r10;
        r24 = r14;
        r115 = r15;
        r22 = -1884325601;
        r111 = r5;
        r112 = r7;
        goto L170
    L177:
        r27 = r1;
        r27.skipToGroupEnd();
        r26 = r31;
        r45 = r38;
        r28 = r5;
        r29 = r7;
        r30 = r9;
        r48 = r10;
        r47 = r14;
        r44 = r15;
        r46 = r39;
        goto L178
    L115:
        r3 = false;
        goto L117
    L105:
        if ((r42 & 805306368) != 0) goto L112;
        if (r1.changedInstance(r40) == false) goto L109;
        int r117 = 536870912;
    L110:
        r4 = r4 | r117;
        goto L112
    L109:
        r117 = 268435456;
        goto L110
    L83:
        if ((r42 & 12582912) != 0) goto L91;
        if (r1.changed(r38) == false) goto L87;
        int r118 = 8388608;
    L88:
        r4 = r4 | r118;
        goto L91
    L87:
        r118 = 4194304;
        goto L88
    L71:
        if ((r43 & 64) != 0) goto L75;
        r15 = r37;
        if (r1.changed(r15) == false) goto L76;
        int r119 = 1048576;
    L77:
        r4 = r4 | r119;
    L76:
        r119 = 524288;
        goto L77
    L75:
        r15 = r37;
        goto L76
    L61:
        if ((196608 & r42) != 0) goto L67;
        r14 = r36;
        if (r1.changed(r14) == false) goto L65;
        int r120 = 131072;
    L66:
        r4 = r4 | r120;
        goto L69
    L65:
        r120 = 65536;
        goto L66
    L49:
        if ((r43 & 16) != 0) goto L53;
        r10 = r35;
        if (r1.changed(r10) == false) goto L54;
        int r121 = 16384;
    L55:
        r4 = r4 | r121;
    L54:
        r121 = 8192;
        goto L55
    L53:
        r10 = r35;
        goto L54
    L39:
        if ((r42 & 3072) != 0) goto L45;
        r9 = r34;
        if (r1.changed(r9) == false) goto L43;
        int r122 = 2048;
    L44:
        r4 = r4 | r122;
        goto L47
    L43:
        r122 = 1024;
        goto L44
    L28:
        if ((r42 & 384) != 0) goto L34;
        r7 = r33;
        if (r1.changed(r7) == false) goto L32;
        int r49 = 256;
    L33:
        r4 = r4 | r49;
        goto L35
    L32:
        r49 = 128;
        goto L33
    L16:
        if ((r43 & 2) != 0) goto L20;
        r5 = r32;
        if (r1.changed(r5) == false) goto L21;
        int r50 = 32;
    L22:
        r4 = r4 | r50;
    L21:
        r50 = 16;
        goto L22
    L20:
        r5 = r32;
        goto L21
    L6:
        if ((r42 & 6) == 0) goto L8;
        r4 = r42;
        goto L14
    L8:
        if (r1.changed(r31) == false) goto L10;
        int r51 = 4;
    L11:
        r4 = r51 | r42;
        goto L14
    L10:
        r51 = 2;
        goto L11
    }

    public static final void LazyColumn(Modifier r31, LazyListState r32, PaddingValues r33, boolean r34, Arrangement.Vertical r35, Alignment.Horizontal r36, FlingBehavior r37, boolean r38, OverscrollEffect r39, final Function1<? super LazyListScope, Unit> r40, Composer r41, final int r42, final int r43) {
        Composer r1 = r41.startRestartGroup(53695811);
        ComposerKt.sourceInformation(r1, "C(LazyColumn)N(modifier,state,contentPadding,reverseLayout,verticalArrangement,horizontalAlignment,flingBehavior,userScrollEnabled,overscrollEffect,content)400@20806L434:LazyDsl.kt#428nma");
        int r2 = r43 & 1;
        if (r2 == 0) goto L6;
        int r4 = r42 | 6;
    L14:
        if ((r42 & 48) == 0) goto L16;
        LazyListState r5 = r32;
    L24:
        int r6 = r43 & 4;
        if (r6 == 0) goto L28;
        r4 = r4 | 384;
    L34:
        PaddingValues r7 = r33;
    L35:
        int r8 = r43 & 8;
        if (r8 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        boolean r9 = r34;
    L47:
        if ((r42 & 24576) == 0) goto L49;
        Arrangement.Vertical r10 = r35;
    L57:
        int r13 = r43 & 32;
        if (r13 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        Alignment.Horizontal r14 = r36;
    L69:
        if ((1572864 & r42) == 0) goto L71;
        FlingBehavior r15 = r37;
    L79:
        int r0 = r43 & 128;
        if (r0 == 0) goto L83;
        r4 = r4 | 12582912;
    L91:
        if ((r42 & 100663296) != 0) goto L102;
        if ((r43 & 256) != 0) goto L98;
        if (r1.changed(r39) == false) goto L98;
        int r18 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L99:
        r4 = r4 | r18;
    L98:
        r18 = 33554432;
    L102:
        if ((r43 & 512) == 0) goto L105;
        r4 = r4 | 805306368;
    L112:
        boolean r19 = true;
        if ((r4 & 306783379) == 306783378) goto L115;
        boolean r3 = true;
    L117:
        if (r1.shouldExecute(r3, r4 & 1) == false) goto L177;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "389@20279L23,395@20633L15,397@20731L26");
        if ((r42 & 1) != 0) goto L121;
    L136:
        if (r2 == 0) goto L138;
        Modifier r11 = (Modifier) Modifier.Companion;
    L140:
        if ((r43 & 2) == 0) goto L142;
        r5 = LazyListStateKt.rememberLazyListState(0, 0, r1, 0, 3);
        r4 = r4 & (-113);
    L142:
        if (r6 == 0) goto L144;
        PaddingValues r12 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L145:
        if (r8 == 0) goto L148;
        r9 = false;
    L148:
        if ((r43 & 16) == 0) goto L154;
        Arrangement r16 = Arrangement.INSTANCE;
        if (r9 == true) goto L152;
        Arrangement.Vertical r17 = r16.getTop();
    L153:
        r4 = r4 & (-57345);
    L155:
        if (r13 == 0) goto L157;
        Alignment.Horizontal r20 = Alignment.Companion.getStart();
    L159:
        if ((r43 & 64) == 0) goto L161;
        FlingBehavior r110 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        r4 = r4 & (-3670017);
    L162:
        if (r0 != 0) goto L166;
        r19 = r38;
    L166:
        if ((r43 & 256) == 0) goto L168;
        r4 = r4 & (-234881025);
        OverscrollEffect r21 = OverscrollKt.rememberOverscrollEffect(r1, 0);
    L169:
        LazyListState r111 = r5;
        PaddingValues r112 = r12;
        Arrangement.Vertical r23 = r17;
        Alignment.Horizontal r22 = r20;
        boolean r113 = r9;
        boolean r114 = r19;
        int r24 = 53695811;
        FlingBehavior r115 = r110;
    L170:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L173;
        ComposerKt.traceEventStart(r24, r4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:399)");
    L173:
        int r25 = r4 >> 3;
        Composer r27 = r1;
        LazyListKt.LazyList(r11, r111, r112, r113, true, r115, r114, r21, 0, r22, r23, null, null, r40, r27, ((((((((r4 & 14) | 24576) | (r4 & 112)) | (r4 & 896)) | (r4 & 7168)) | (458752 & r25)) | (3670016 & r25)) | (r25 & 29360128)) | ((r4 << 12) & 1879048192), ((r4 >> 12) & 14) | ((r4 >> 18) & 7168), 6400);
        if (ComposerKt.isTraceInProgress() == false) goto L176;
        ComposerKt.traceEventEnd();
    L176:
        final Modifier r26 = r11;
        final LazyListState r28 = r111;
        final PaddingValues r29 = r112;
        final boolean r30 = r113;
        final FlingBehavior r44 = r115;
        final boolean r45 = r114;
        final OverscrollEffect r46 = r21;
        final Alignment.Horizontal r47 = r22;
        final Arrangement.Vertical r48 = r23;
    L178:
        ScopeUpdateScope r116 = r27.endRestartGroup();
        if (r116 == null) goto L182;
        r116.updateScope(new LazyDslKt$$ExternalSyntheticLambda0(r26, r28, r29, r30, r48, r47, r44, r45, r46, r40, r42, r43));
        return;
    L182:
        return;
    L168:
        r21 = r39;
        goto L169
    L161:
        r110 = r15;
        goto L162
    L157:
        r20 = r14;
        goto L159
    L152:
        r17 = r16.getBottom();
        goto L153
    L154:
        r17 = r10;
        goto L155
    L144:
        r12 = r7;
        goto L145
    L138:
        r11 = r31;
        goto L140
    L121:
        if (r1.getDefaultsInvalid() == true) goto L136;
        r1.skipToGroupEnd();
        if ((r43 & 2) == 0) goto L127;
        r4 = r4 & (-113);
    L127:
        if ((r43 & 16) == 0) goto L130;
        r4 = r4 & (-57345);
    L130:
        if ((r43 & 64) == 0) goto L133;
        r4 = r4 & (-3670017);
    L133:
        if ((r43 & 256) == 0) goto L135;
        r4 = r4 & (-234881025);
    L135:
        r11 = r31;
        r114 = r38;
        r21 = r39;
        r113 = r9;
        r23 = r10;
        r22 = r14;
        r115 = r15;
        r24 = 53695811;
        r111 = r5;
        r112 = r7;
        goto L170
    L177:
        r27 = r1;
        r27.skipToGroupEnd();
        r26 = r31;
        r45 = r38;
        r28 = r5;
        r29 = r7;
        r30 = r9;
        r48 = r10;
        r47 = r14;
        r44 = r15;
        r46 = r39;
        goto L178
    L115:
        r3 = false;
        goto L117
    L105:
        if ((r42 & 805306368) != 0) goto L112;
        if (r1.changedInstance(r40) == false) goto L109;
        int r117 = 536870912;
    L110:
        r4 = r4 | r117;
        goto L112
    L109:
        r117 = 268435456;
        goto L110
    L83:
        if ((r42 & 12582912) != 0) goto L91;
        if (r1.changed(r38) == false) goto L87;
        int r118 = 8388608;
    L88:
        r4 = r4 | r118;
        goto L91
    L87:
        r118 = 4194304;
        goto L88
    L71:
        if ((r43 & 64) != 0) goto L75;
        r15 = r37;
        if (r1.changed(r15) == false) goto L76;
        int r119 = 1048576;
    L77:
        r4 = r4 | r119;
    L76:
        r119 = 524288;
        goto L77
    L75:
        r15 = r37;
        goto L76
    L61:
        if ((196608 & r42) != 0) goto L67;
        r14 = r36;
        if (r1.changed(r14) == false) goto L65;
        int r120 = 131072;
    L66:
        r4 = r4 | r120;
        goto L69
    L65:
        r120 = 65536;
        goto L66
    L49:
        if ((r43 & 16) != 0) goto L53;
        r10 = r35;
        if (r1.changed(r10) == false) goto L54;
        int r121 = 16384;
    L55:
        r4 = r4 | r121;
    L54:
        r121 = 8192;
        goto L55
    L53:
        r10 = r35;
        goto L54
    L39:
        if ((r42 & 3072) != 0) goto L45;
        r9 = r34;
        if (r1.changed(r9) == false) goto L43;
        int r122 = 2048;
    L44:
        r4 = r4 | r122;
        goto L47
    L43:
        r122 = 1024;
        goto L44
    L28:
        if ((r42 & 384) != 0) goto L34;
        r7 = r33;
        if (r1.changed(r7) == false) goto L32;
        int r49 = 256;
    L33:
        r4 = r4 | r49;
        goto L35
    L32:
        r49 = 128;
        goto L33
    L16:
        if ((r43 & 2) != 0) goto L20;
        r5 = r32;
        if (r1.changed(r5) == false) goto L21;
        int r50 = 32;
    L22:
        r4 = r4 | r50;
    L21:
        r50 = 16;
        goto L22
    L20:
        r5 = r32;
        goto L21
    L6:
        if ((r42 & 6) == 0) goto L8;
        r4 = r42;
        goto L14
    L8:
        if (r1.changed(r31) == false) goto L10;
        int r51 = 4;
    L11:
        r4 = r51 | r42;
        goto L14
    L10:
        r51 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ void LazyColumn(Modifier r25, LazyListState r26, PaddingValues r27, boolean r28, Arrangement.Vertical r29, Alignment.Horizontal r30, FlingBehavior r31, boolean r32, final Function1 r33, Composer r34, final int r35, final int r36) {
        Composer r1 = r34.startRestartGroup(-740714857);
        ComposerKt.sourceInformation(r1, "C(LazyColumn)N(modifier,state,contentPadding,reverseLayout,verticalArrangement,horizontalAlignment,flingBehavior,userScrollEnabled,content)438@22230L26,429@21871L419:LazyDsl.kt#428nma");
        int r2 = r36 & 1;
        if (r2 == 0) goto L6;
        int r4 = r35 | 6;
    L14:
        if ((r35 & 48) == 0) goto L16;
        LazyListState r5 = r26;
    L24:
        int r6 = r36 & 4;
        if (r6 == 0) goto L28;
        r4 = r4 | 384;
    L34:
        PaddingValues r7 = r27;
    L35:
        int r8 = r36 & 8;
        if (r8 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        boolean r9 = r28;
    L47:
        if ((r35 & 24576) == 0) goto L49;
        Arrangement.Vertical r12 = r29;
    L57:
        int r13 = r36 & 32;
        if (r13 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        Alignment.Horizontal r14 = r30;
    L69:
        if ((1572864 & r35) == 0) goto L71;
        FlingBehavior r15 = r31;
    L79:
        int r0 = r36 & 128;
        if (r0 == 0) goto L83;
        r4 = r4 | 12582912;
    L91:
        if ((r36 & 256) == 0) goto L94;
        r4 = r4 | 100663296;
    L102:
        if ((r4 & 38347923) == 38347922) goto L104;
        boolean r3 = true;
    L106:
        if (r1.shouldExecute(r3, r4 & 1) == false) goto L159;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "419@21414L23,425@21768L15");
        if ((r35 & 1) != 0) goto L110;
    L122:
        if (r2 == 0) goto L124;
        Modifier r10 = (Modifier) Modifier.Companion;
    L126:
        if ((r36 & 2) == 0) goto L128;
        r5 = LazyListStateKt.rememberLazyListState(0, 0, r1, 0, 3);
        r4 = r4 & (-113);
    L128:
        if (r6 == 0) goto L130;
        PaddingValues r11 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L131:
        if (r8 == 0) goto L134;
        r9 = false;
    L134:
        if ((r36 & 16) == 0) goto L140;
        Arrangement r16 = Arrangement.INSTANCE;
        if (r9 == true) goto L138;
        Arrangement.Vertical r17 = r16.getTop();
    L139:
        r4 = r4 & (-57345);
    L141:
        if (r13 == 0) goto L143;
        Alignment.Horizontal r18 = Alignment.Companion.getStart();
    L145:
        if ((r36 & 64) == 0) goto L147;
        FlingBehavior r19 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        r4 = r4 & (-3670017);
    L148:
        if (r0 == 0) goto L150;
        boolean r110 = true;
    L151:
        FlingBehavior r111 = r19;
        Modifier r112 = r10;
        int r20 = -740714857;
    L152:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L155;
        ComposerKt.traceEventStart(r20, r4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:428)");
    L155:
        Composer r22 = r1;
        LazyColumn(r112, r5, r11, r9, r17, r18, r111, r110, OverscrollKt.rememberOverscrollEffect(r1, 0), r33, r22, (33554430 & r4) | ((r4 << 3) & 1879048192), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L158;
        ComposerKt.traceEventEnd();
    L158:
        final Modifier r21 = r112;
        final LazyListState r23 = r5;
        final PaddingValues r24 = r11;
        final boolean r37 = r9;
        final Arrangement.Vertical r38 = r17;
        final Alignment.Horizontal r39 = r18;
        final FlingBehavior r40 = r111;
        final boolean r41 = r110;
    L160:
        ScopeUpdateScope r113 = r22.endRestartGroup();
        if (r113 == null) goto L164;
        r113.updateScope(new LazyDslKt$$ExternalSyntheticLambda3(r21, r23, r24, r37, r38, r39, r40, r41, r33, r35, r36));
        return;
    L164:
        return;
    L150:
        r110 = r32;
        goto L151
    L147:
        r19 = r15;
        goto L148
    L143:
        r18 = r14;
        goto L145
    L138:
        r17 = r16.getBottom();
        goto L139
    L140:
        r17 = r12;
        goto L141
    L130:
        r11 = r7;
        goto L131
    L124:
        r10 = r25;
        goto L126
    L110:
        if (r1.getDefaultsInvalid() == true) goto L122;
        r1.skipToGroupEnd();
        if ((r36 & 2) == 0) goto L116;
        r4 = r4 & (-113);
    L116:
        if ((r36 & 16) == 0) goto L119;
        r4 = r4 & (-57345);
    L119:
        if ((r36 & 64) == 0) goto L121;
        r4 = r4 & (-3670017);
    L121:
        r110 = r32;
        r5 = r5;
        r17 = r12;
        r18 = r14;
        r111 = r15;
        r20 = -740714857;
        r112 = r25;
        r11 = r7;
        r9 = r9;
        goto L152
    L159:
        r22 = r1;
        r22.skipToGroupEnd();
        r21 = r25;
        r41 = r32;
        r23 = r5;
        r24 = r7;
        r37 = r9;
        r38 = r12;
        r39 = r14;
        r40 = r15;
        goto L160
    L104:
        r3 = false;
        goto L106
    L94:
        if ((r35 & 100663296) != 0) goto L102;
        if (r1.changedInstance(r33) == false) goto L98;
        int r114 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L99:
        r4 = r4 | r114;
        goto L102
    L98:
        r114 = 33554432;
        goto L99
    L83:
        if ((r35 & 12582912) != 0) goto L91;
        if (r1.changed(r32) == false) goto L87;
        int r115 = 8388608;
    L88:
        r4 = r4 | r115;
        goto L91
    L87:
        r115 = 4194304;
        goto L88
    L71:
        if ((r36 & 64) != 0) goto L75;
        r15 = r31;
        if (r1.changed(r15) == false) goto L76;
        int r116 = 1048576;
    L77:
        r4 = r4 | r116;
    L76:
        r116 = 524288;
        goto L77
    L75:
        r15 = r31;
        goto L76
    L61:
        if ((196608 & r35) != 0) goto L67;
        r14 = r30;
        if (r1.changed(r14) == false) goto L65;
        int r117 = 131072;
    L66:
        r4 = r4 | r117;
        goto L69
    L65:
        r117 = 65536;
        goto L66
    L49:
        if ((r36 & 16) != 0) goto L53;
        r12 = r29;
        if (r1.changed(r12) == false) goto L54;
        int r118 = 16384;
    L55:
        r4 = r4 | r118;
    L54:
        r118 = 8192;
        goto L55
    L53:
        r12 = r29;
        goto L54
    L39:
        if ((r35 & 3072) != 0) goto L45;
        r9 = r28;
        if (r1.changed(r9) == false) goto L43;
        int r119 = 2048;
    L44:
        r4 = r4 | r119;
        goto L47
    L43:
        r119 = 1024;
        goto L44
    L28:
        if ((r35 & 384) != 0) goto L34;
        r7 = r27;
        if (r1.changed(r7) == false) goto L32;
        int r42 = 256;
    L33:
        r4 = r4 | r42;
        goto L35
    L32:
        r42 = 128;
        goto L33
    L16:
        if ((r36 & 2) != 0) goto L20;
        r5 = r26;
        if (r1.changed(r5) == false) goto L21;
        int r43 = 32;
    L22:
        r4 = r4 | r43;
    L21:
        r43 = 16;
        goto L22
    L20:
        r5 = r26;
        goto L21
    L6:
        if ((r35 & 6) == 0) goto L8;
        r4 = r35;
        goto L14
    L8:
        if (r1.changed(r25) == false) goto L10;
        int r44 = 4;
    L11:
        r4 = r44 | r35;
        goto L14
    L10:
        r44 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ void LazyColumn(Modifier r24, LazyListState r25, PaddingValues r26, boolean r27, Arrangement.Vertical r28, Alignment.Horizontal r29, FlingBehavior r30, final Function1 r31, Composer r32, final int r33, final int r34) {
        Composer r1 = r32.startRestartGroup(-563353797);
        ComposerKt.sourceInformation(r1, "C(LazyColumn)N(modifier,state,contentPadding,reverseLayout,verticalArrangement,horizontalAlignment,flingBehavior,content)456@22882L351:LazyDsl.kt#428nma");
        int r2 = r34 & 1;
        if (r2 == 0) goto L6;
        int r4 = r33 | 6;
    L14:
        if ((r33 & 48) == 0) goto L16;
        LazyListState r5 = r25;
    L24:
        int r6 = r34 & 4;
        if (r6 == 0) goto L28;
        r4 = r4 | 384;
    L34:
        PaddingValues r7 = r26;
    L35:
        int r8 = r34 & 8;
        if (r8 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        boolean r11 = r27;
    L47:
        if ((r33 & 24576) == 0) goto L49;
        Arrangement.Vertical r12 = r28;
    L57:
        int r13 = r34 & 32;
        if (r13 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        Alignment.Horizontal r14 = r29;
    L69:
        if ((1572864 & r33) == 0) goto L71;
        FlingBehavior r15 = r30;
    L79:
        int r17 = 12582912;
        if ((r34 & 128) == 0) goto L83;
        r4 = r4 | 12582912;
    L91:
        if ((r4 & 4793491) == 4793490) goto L93;
        boolean r0 = true;
    L95:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L143;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "447@22464L23,453@22818L15");
        if ((r33 & 1) != 0) goto L99;
    L112:
        if (r2 == 0) goto L114;
        Modifier r3 = (Modifier) Modifier.Companion;
    L116:
        if ((r34 & 2) == 0) goto L118;
        r5 = LazyListStateKt.rememberLazyListState(0, 0, r1, 0, 3);
        r4 = r4 & (-113);
    L118:
        if (r6 == 0) goto L120;
        PaddingValues r9 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L121:
        if (r8 == 0) goto L124;
        r11 = false;
    L124:
        if ((r34 & 16) == 0) goto L130;
        Arrangement r10 = Arrangement.INSTANCE;
        if (r11 == true) goto L128;
        Arrangement.Vertical r16 = r10.getTop();
    L129:
        r4 = r4 & (-57345);
        r12 = r16;
        goto L130
    L128:
        r16 = r10.getBottom();
    L130:
        if (r13 == 0) goto L133;
        r14 = Alignment.Companion.getStart();
    L133:
        if ((r34 & 64) == 0) goto L135;
        r4 = r4 & (-3670017);
        PaddingValues r18 = r9;
        Arrangement.Vertical r19 = r12;
        Alignment.Horizontal r110 = r14;
        LazyListState r111 = r5;
        boolean r112 = r11;
        Modifier r113 = r3;
        r17 = 12582912;
        r15 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        int r20 = -563353797;
    L136:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L139;
        ComposerKt.traceEventStart(r20, r4, -1, "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:455)");
    L139:
        Composer r21 = r1;
        LazyColumn(r113, r111, r18, r112, r19, r110, r15, true, null, r31, r21, (((((((r17 | (r4 & 14)) | (r4 & 112)) | (r4 & 896)) | (r4 & 7168)) | (57344 & r4)) | (458752 & r4)) | (3670016 & r4)) | ((r4 << 6) & 1879048192), 256);
        if (ComposerKt.isTraceInProgress() == false) goto L142;
        ComposerKt.traceEventEnd();
    L142:
        final Modifier r22 = r113;
        final LazyListState r23 = r111;
        final PaddingValues r35 = r18;
        final boolean r36 = r112;
        final Arrangement.Vertical r37 = r19;
        final Alignment.Horizontal r38 = r110;
        final FlingBehavior r39 = r15;
    L144:
        ScopeUpdateScope r114 = r21.endRestartGroup();
        if (r114 == null) goto L148;
        r114.updateScope(new LazyDslKt$$ExternalSyntheticLambda1(r22, r23, r35, r36, r37, r38, r39, r31, r33, r34));
        return;
    L148:
        return;
    L135:
        r18 = r9;
        r110 = r14;
        r20 = -563353797;
        r112 = r11;
        r113 = r3;
    L111:
        r19 = r12;
        r111 = r5;
        goto L136
    L120:
        r9 = r7;
        goto L121
    L114:
        r3 = r24;
        goto L116
    L99:
        if (r1.getDefaultsInvalid() == true) goto L112;
        r1.skipToGroupEnd();
        if ((r34 & 2) == 0) goto L105;
        r4 = r4 & (-113);
    L105:
        if ((r34 & 16) == 0) goto L108;
        r4 = r4 & (-57345);
    L108:
        if ((r34 & 64) == 0) goto L110;
        r4 = r4 & (-3670017);
    L110:
        r18 = r7;
        r110 = r14;
        r20 = -563353797;
        r112 = r11;
        r113 = r24;
        goto L111
    L143:
        r21 = r1;
        r21.skipToGroupEnd();
        r22 = r24;
        r23 = r5;
        r35 = r7;
        r36 = r11;
        r37 = r12;
        r38 = r14;
        r39 = r15;
        goto L144
    L93:
        r0 = false;
        goto L95
    L83:
        if ((r33 & 12582912) != 0) goto L91;
        if (r1.changedInstance(r31) == false) goto L87;
        int r115 = 8388608;
    L88:
        r4 = r4 | r115;
        goto L91
    L87:
        r115 = 4194304;
        goto L88
    L71:
        if ((r34 & 64) != 0) goto L75;
        r15 = r30;
        if (r1.changed(r15) == false) goto L76;
        int r116 = 1048576;
    L77:
        r4 = r4 | r116;
    L76:
        r116 = 524288;
        goto L77
    L75:
        r15 = r30;
        goto L76
    L61:
        if ((196608 & r33) != 0) goto L67;
        r14 = r29;
        if (r1.changed(r14) == false) goto L65;
        int r117 = 131072;
    L66:
        r4 = r4 | r117;
        goto L69
    L65:
        r117 = 65536;
        goto L66
    L49:
        if ((r34 & 16) != 0) goto L53;
        r12 = r28;
        if (r1.changed(r12) == false) goto L54;
        int r118 = 16384;
    L55:
        r4 = r4 | r118;
    L54:
        r118 = 8192;
        goto L55
    L53:
        r12 = r28;
        goto L54
    L39:
        if ((r33 & 3072) != 0) goto L45;
        r11 = r27;
        if (r1.changed(r11) == false) goto L43;
        int r119 = 2048;
    L44:
        r4 = r4 | r119;
        goto L47
    L43:
        r119 = 1024;
        goto L44
    L28:
        if ((r33 & 384) != 0) goto L34;
        r7 = r26;
        if (r1.changed(r7) == false) goto L32;
        int r40 = 256;
    L33:
        r4 = r4 | r40;
        goto L35
    L32:
        r40 = 128;
        goto L33
    L16:
        if ((r34 & 2) != 0) goto L20;
        r5 = r25;
        if (r1.changed(r5) == false) goto L21;
        int r41 = 32;
    L22:
        r4 = r4 | r41;
    L21:
        r41 = 16;
        goto L22
    L20:
        r5 = r25;
        goto L21
    L6:
        if ((r33 & 6) == 0) goto L8;
        r4 = r33;
        goto L14
    L8:
        if (r1.changed(r24) == false) goto L10;
        int r42 = 4;
    L11:
        r4 = r42 | r33;
        goto L14
    L10:
        r42 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ void LazyRow(Modifier r25, LazyListState r26, PaddingValues r27, boolean r28, Arrangement.Horizontal r29, Alignment.Vertical r30, FlingBehavior r31, boolean r32, final Function1 r33, Composer r34, final int r35, final int r36) {
        Composer r1 = r34.startRestartGroup(-1724297413);
        ComposerKt.sourceInformation(r1, "C(LazyRow)N(modifier,state,contentPadding,reverseLayout,horizontalArrangement,verticalAlignment,flingBehavior,userScrollEnabled,content)492@24214L26,483@23858L416:LazyDsl.kt#428nma");
        int r2 = r36 & 1;
        if (r2 == 0) goto L6;
        int r4 = r35 | 6;
    L14:
        if ((r35 & 48) == 0) goto L16;
        LazyListState r5 = r26;
    L24:
        int r6 = r36 & 4;
        if (r6 == 0) goto L28;
        r4 = r4 | 384;
    L34:
        PaddingValues r7 = r27;
    L35:
        int r8 = r36 & 8;
        if (r8 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        boolean r9 = r28;
    L47:
        if ((r35 & 24576) == 0) goto L49;
        Arrangement.Horizontal r12 = r29;
    L57:
        int r13 = r36 & 32;
        if (r13 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        Alignment.Vertical r14 = r30;
    L69:
        if ((1572864 & r35) == 0) goto L71;
        FlingBehavior r15 = r31;
    L79:
        int r0 = r36 & 128;
        if (r0 == 0) goto L83;
        r4 = r4 | 12582912;
    L91:
        if ((r36 & 256) == 0) goto L94;
        r4 = r4 | 100663296;
    L102:
        if ((r4 & 38347923) == 38347922) goto L104;
        boolean r3 = true;
    L106:
        if (r1.shouldExecute(r3, r4 & 1) == false) goto L159;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "473@23404L23,479@23755L15");
        if ((r35 & 1) != 0) goto L110;
    L122:
        if (r2 == 0) goto L124;
        Modifier r10 = (Modifier) Modifier.Companion;
    L126:
        if ((r36 & 2) == 0) goto L128;
        r5 = LazyListStateKt.rememberLazyListState(0, 0, r1, 0, 3);
        r4 = r4 & (-113);
    L128:
        if (r6 == 0) goto L130;
        PaddingValues r11 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L131:
        if (r8 == 0) goto L134;
        r9 = false;
    L134:
        if ((r36 & 16) == 0) goto L140;
        Arrangement r16 = Arrangement.INSTANCE;
        if (r9 == true) goto L138;
        Arrangement.Horizontal r17 = r16.getStart();
    L139:
        r4 = r4 & (-57345);
    L141:
        if (r13 == 0) goto L143;
        Alignment.Vertical r18 = Alignment.Companion.getTop();
    L145:
        if ((r36 & 64) == 0) goto L147;
        FlingBehavior r19 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        r4 = r4 & (-3670017);
    L148:
        if (r0 == 0) goto L150;
        boolean r110 = true;
    L151:
        FlingBehavior r111 = r19;
        Modifier r112 = r10;
        int r20 = -1724297413;
    L152:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L155;
        ComposerKt.traceEventStart(r20, r4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:482)");
    L155:
        Composer r22 = r1;
        LazyRow(r112, r5, r11, r9, r17, r18, r111, r110, OverscrollKt.rememberOverscrollEffect(r1, 0), r33, r22, (33554430 & r4) | ((r4 << 3) & 1879048192), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L158;
        ComposerKt.traceEventEnd();
    L158:
        final Modifier r21 = r112;
        final LazyListState r23 = r5;
        final PaddingValues r24 = r11;
        final boolean r37 = r9;
        final Arrangement.Horizontal r38 = r17;
        final Alignment.Vertical r39 = r18;
        final FlingBehavior r40 = r111;
        final boolean r41 = r110;
    L160:
        ScopeUpdateScope r113 = r22.endRestartGroup();
        if (r113 == null) goto L164;
        r113.updateScope(new LazyDslKt$$ExternalSyntheticLambda4(r21, r23, r24, r37, r38, r39, r40, r41, r33, r35, r36));
        return;
    L164:
        return;
    L150:
        r110 = r32;
        goto L151
    L147:
        r19 = r15;
        goto L148
    L143:
        r18 = r14;
        goto L145
    L138:
        r17 = r16.getEnd();
        goto L139
    L140:
        r17 = r12;
        goto L141
    L130:
        r11 = r7;
        goto L131
    L124:
        r10 = r25;
        goto L126
    L110:
        if (r1.getDefaultsInvalid() == true) goto L122;
        r1.skipToGroupEnd();
        if ((r36 & 2) == 0) goto L116;
        r4 = r4 & (-113);
    L116:
        if ((r36 & 16) == 0) goto L119;
        r4 = r4 & (-57345);
    L119:
        if ((r36 & 64) == 0) goto L121;
        r4 = r4 & (-3670017);
    L121:
        r110 = r32;
        r5 = r5;
        r17 = r12;
        r18 = r14;
        r111 = r15;
        r20 = -1724297413;
        r112 = r25;
        r11 = r7;
        r9 = r9;
        goto L152
    L159:
        r22 = r1;
        r22.skipToGroupEnd();
        r21 = r25;
        r41 = r32;
        r23 = r5;
        r24 = r7;
        r37 = r9;
        r38 = r12;
        r39 = r14;
        r40 = r15;
        goto L160
    L104:
        r3 = false;
        goto L106
    L94:
        if ((r35 & 100663296) != 0) goto L102;
        if (r1.changedInstance(r33) == false) goto L98;
        int r114 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
    L99:
        r4 = r4 | r114;
        goto L102
    L98:
        r114 = 33554432;
        goto L99
    L83:
        if ((r35 & 12582912) != 0) goto L91;
        if (r1.changed(r32) == false) goto L87;
        int r115 = 8388608;
    L88:
        r4 = r4 | r115;
        goto L91
    L87:
        r115 = 4194304;
        goto L88
    L71:
        if ((r36 & 64) != 0) goto L75;
        r15 = r31;
        if (r1.changed(r15) == false) goto L76;
        int r116 = 1048576;
    L77:
        r4 = r4 | r116;
    L76:
        r116 = 524288;
        goto L77
    L75:
        r15 = r31;
        goto L76
    L61:
        if ((196608 & r35) != 0) goto L67;
        r14 = r30;
        if (r1.changed(r14) == false) goto L65;
        int r117 = 131072;
    L66:
        r4 = r4 | r117;
        goto L69
    L65:
        r117 = 65536;
        goto L66
    L49:
        if ((r36 & 16) != 0) goto L53;
        r12 = r29;
        if (r1.changed(r12) == false) goto L54;
        int r118 = 16384;
    L55:
        r4 = r4 | r118;
    L54:
        r118 = 8192;
        goto L55
    L53:
        r12 = r29;
        goto L54
    L39:
        if ((r35 & 3072) != 0) goto L45;
        r9 = r28;
        if (r1.changed(r9) == false) goto L43;
        int r119 = 2048;
    L44:
        r4 = r4 | r119;
        goto L47
    L43:
        r119 = 1024;
        goto L44
    L28:
        if ((r35 & 384) != 0) goto L34;
        r7 = r27;
        if (r1.changed(r7) == false) goto L32;
        int r42 = 256;
    L33:
        r4 = r4 | r42;
        goto L35
    L32:
        r42 = 128;
        goto L33
    L16:
        if ((r36 & 2) != 0) goto L20;
        r5 = r26;
        if (r1.changed(r5) == false) goto L21;
        int r43 = 32;
    L22:
        r4 = r4 | r43;
    L21:
        r43 = 16;
        goto L22
    L20:
        r5 = r26;
        goto L21
    L6:
        if ((r35 & 6) == 0) goto L8;
        r4 = r35;
        goto L14
    L8:
        if (r1.changed(r25) == false) goto L10;
        int r44 = 4;
    L11:
        r4 = r44 | r35;
        goto L14
    L10:
        r44 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ void LazyRow(Modifier r24, LazyListState r25, PaddingValues r26, boolean r27, Arrangement.Horizontal r28, Alignment.Vertical r29, FlingBehavior r30, final Function1 r31, Composer r32, final int r33, final int r34) {
        Composer r1 = r32.startRestartGroup(407929823);
        ComposerKt.sourceInformation(r1, "C(LazyRow)N(modifier,state,contentPadding,reverseLayout,horizontalArrangement,verticalAlignment,flingBehavior,content)510@24860L348:LazyDsl.kt#428nma");
        int r2 = r34 & 1;
        if (r2 == 0) goto L6;
        int r4 = r33 | 6;
    L14:
        if ((r33 & 48) == 0) goto L16;
        LazyListState r5 = r25;
    L24:
        int r6 = r34 & 4;
        if (r6 == 0) goto L28;
        r4 = r4 | 384;
    L34:
        PaddingValues r7 = r26;
    L35:
        int r8 = r34 & 8;
        if (r8 == 0) goto L39;
        r4 = r4 | 3072;
    L45:
        boolean r11 = r27;
    L47:
        if ((r33 & 24576) == 0) goto L49;
        Arrangement.Horizontal r12 = r28;
    L57:
        int r13 = r34 & 32;
        if (r13 == 0) goto L61;
        r4 = r4 | 196608;
    L67:
        Alignment.Vertical r14 = r29;
    L69:
        if ((1572864 & r33) == 0) goto L71;
        FlingBehavior r15 = r30;
    L79:
        int r17 = 12582912;
        if ((r34 & 128) == 0) goto L83;
        r4 = r4 | 12582912;
    L91:
        if ((r4 & 4793491) == 4793490) goto L93;
        boolean r0 = true;
    L95:
        if (r1.shouldExecute(r0, r4 & 1) == false) goto L143;
        r1.startDefaults();
        ComposerKt.sourceInformation(r1, "501@24445L23,507@24796L15");
        if ((r33 & 1) != 0) goto L99;
    L112:
        if (r2 == 0) goto L114;
        Modifier r3 = (Modifier) Modifier.Companion;
    L116:
        if ((r34 & 2) == 0) goto L118;
        r5 = LazyListStateKt.rememberLazyListState(0, 0, r1, 0, 3);
        r4 = r4 & (-113);
    L118:
        if (r6 == 0) goto L120;
        PaddingValues r9 = PaddingKt.m1017PaddingValues0680j_4(Dp.constructor-impl(0));
    L121:
        if (r8 == 0) goto L124;
        r11 = false;
    L124:
        if ((r34 & 16) == 0) goto L130;
        Arrangement r10 = Arrangement.INSTANCE;
        if (r11 == true) goto L128;
        Arrangement.Horizontal r16 = r10.getStart();
    L129:
        r4 = r4 & (-57345);
        r12 = r16;
        goto L130
    L128:
        r16 = r10.getEnd();
    L130:
        if (r13 == 0) goto L133;
        r14 = Alignment.Companion.getTop();
    L133:
        if ((r34 & 64) == 0) goto L135;
        r4 = r4 & (-3670017);
        PaddingValues r18 = r9;
        Arrangement.Horizontal r19 = r12;
        Alignment.Vertical r110 = r14;
        LazyListState r111 = r5;
        boolean r112 = r11;
        Modifier r113 = r3;
        r17 = 12582912;
        r15 = ScrollableDefaults.INSTANCE.flingBehavior(r1, 6);
        int r20 = 407929823;
    L136:
        r1.endDefaults();
        if (ComposerKt.isTraceInProgress() == false) goto L139;
        ComposerKt.traceEventStart(r20, r4, -1, "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:509)");
    L139:
        Composer r21 = r1;
        LazyRow(r113, r111, r18, r112, r19, r110, r15, true, null, r31, r21, (((((((r17 | (r4 & 14)) | (r4 & 112)) | (r4 & 896)) | (r4 & 7168)) | (57344 & r4)) | (458752 & r4)) | (3670016 & r4)) | ((r4 << 6) & 1879048192), 256);
        if (ComposerKt.isTraceInProgress() == false) goto L142;
        ComposerKt.traceEventEnd();
    L142:
        final Modifier r22 = r113;
        final LazyListState r23 = r111;
        final PaddingValues r35 = r18;
        final boolean r36 = r112;
        final Arrangement.Horizontal r37 = r19;
        final Alignment.Vertical r38 = r110;
        final FlingBehavior r39 = r15;
    L144:
        ScopeUpdateScope r114 = r21.endRestartGroup();
        if (r114 == null) goto L148;
        r114.updateScope(new LazyDslKt$$ExternalSyntheticLambda5(r22, r23, r35, r36, r37, r38, r39, r31, r33, r34));
        return;
    L148:
        return;
    L135:
        r18 = r9;
        r110 = r14;
        r20 = 407929823;
        r112 = r11;
        r113 = r3;
    L111:
        r19 = r12;
        r111 = r5;
        goto L136
    L120:
        r9 = r7;
        goto L121
    L114:
        r3 = r24;
        goto L116
    L99:
        if (r1.getDefaultsInvalid() == true) goto L112;
        r1.skipToGroupEnd();
        if ((r34 & 2) == 0) goto L105;
        r4 = r4 & (-113);
    L105:
        if ((r34 & 16) == 0) goto L108;
        r4 = r4 & (-57345);
    L108:
        if ((r34 & 64) == 0) goto L110;
        r4 = r4 & (-3670017);
    L110:
        r18 = r7;
        r110 = r14;
        r20 = 407929823;
        r112 = r11;
        r113 = r24;
        goto L111
    L143:
        r21 = r1;
        r21.skipToGroupEnd();
        r22 = r24;
        r23 = r5;
        r35 = r7;
        r36 = r11;
        r37 = r12;
        r38 = r14;
        r39 = r15;
        goto L144
    L93:
        r0 = false;
        goto L95
    L83:
        if ((r33 & 12582912) != 0) goto L91;
        if (r1.changedInstance(r31) == false) goto L87;
        int r115 = 8388608;
    L88:
        r4 = r4 | r115;
        goto L91
    L87:
        r115 = 4194304;
        goto L88
    L71:
        if ((r34 & 64) != 0) goto L75;
        r15 = r30;
        if (r1.changed(r15) == false) goto L76;
        int r116 = 1048576;
    L77:
        r4 = r4 | r116;
    L76:
        r116 = 524288;
        goto L77
    L75:
        r15 = r30;
        goto L76
    L61:
        if ((196608 & r33) != 0) goto L67;
        r14 = r29;
        if (r1.changed(r14) == false) goto L65;
        int r117 = 131072;
    L66:
        r4 = r4 | r117;
        goto L69
    L65:
        r117 = 65536;
        goto L66
    L49:
        if ((r34 & 16) != 0) goto L53;
        r12 = r28;
        if (r1.changed(r12) == false) goto L54;
        int r118 = 16384;
    L55:
        r4 = r4 | r118;
    L54:
        r118 = 8192;
        goto L55
    L53:
        r12 = r28;
        goto L54
    L39:
        if ((r33 & 3072) != 0) goto L45;
        r11 = r27;
        if (r1.changed(r11) == false) goto L43;
        int r119 = 2048;
    L44:
        r4 = r4 | r119;
        goto L47
    L43:
        r119 = 1024;
        goto L44
    L28:
        if ((r33 & 384) != 0) goto L34;
        r7 = r26;
        if (r1.changed(r7) == false) goto L32;
        int r40 = 256;
    L33:
        r4 = r4 | r40;
        goto L35
    L32:
        r40 = 128;
        goto L33
    L16:
        if ((r34 & 2) != 0) goto L20;
        r5 = r25;
        if (r1.changed(r5) == false) goto L21;
        int r41 = 32;
    L22:
        r4 = r4 | r41;
    L21:
        r41 = 16;
        goto L22
    L20:
        r5 = r25;
        goto L21
    L6:
        if ((r33 & 6) == 0) goto L8;
        r4 = r33;
        goto L14
    L8:
        if (r1.changed(r24) == false) goto L10;
        int r42 = 4;
    L11:
        r4 = r42 | r33;
        goto L14
    L10:
        r42 = 2;
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ <T> void items(LazyListScope r3, List<? extends T> r4, Function1<? super T, ? extends Object> r5, Function4<? super LazyItemScope, ? super T, ? super Composer, ? super Integer, Unit> r6) {
        AnonymousClass1 r0 = AnonymousClass1.INSTANCE;
        int r1 = r4.size();
        if (r5 == null) goto L5;
        AnonymousClass2 r2 = new AnonymousClass2(r5, r4);
    L6:
        r3.items(r1, r2, new AnonymousClass3(r0, r4), (Function4) ComposableLambdaKt.composableLambdaInstance(802480018, true, new AnonymousClass4(r6, r4)));
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void items$default(LazyListScope r1, List r2, Function1 r3, Function4 r4, int r5, Object r6) {
        AnonymousClass2 r7 = null;
        if ((r5 & 2) == 0) goto L5;
        r3 = null;
    L5:
        AnonymousClass1 r8 = AnonymousClass1.INSTANCE;
        int r0 = r2.size();
        if (r3 == null) goto L8;
        r7 = new AnonymousClass2(r3, r2);
    L8:
        r1.items(r0, r7, new AnonymousClass3(r8, r2), (Function4) ComposableLambdaKt.composableLambdaInstance(802480018, true, new AnonymousClass4(r4, r2)));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ <T> void itemsIndexed(LazyListScope r3, List<? extends T> r4, Function2<? super Integer, ? super T, ? extends Object> r5, Function5<? super LazyItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r6) {
        int r0 = r4.size();
        if (r5 == null) goto L5;
        C01502 r1 = new C01502(r5, r4);
    L6:
        r3.items(r0, r1, new LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$1(r4), (Function4) ComposableLambdaKt.composableLambdaInstance(2039820996, true, new C01524(r6, r4)));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void itemsIndexed$default(LazyListScope r1, List r2, Function2 r3, Function5 r4, int r5, Object r6) {
        C01502 r7 = null;
        if ((r5 & 2) == 0) goto L5;
        r3 = null;
    L5:
        int r8 = r2.size();
        if (r3 == null) goto L8;
        r7 = new C01502(r3, r2);
    L8:
        r1.items(r8, r7, new LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$1(r2), (Function4) ComposableLambdaKt.composableLambdaInstance(2039820996, true, new C01524(r4, r2)));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ <T> void items(LazyListScope r3, T[] r4, Function1<? super T, ? extends Object> r5, Function4<? super LazyItemScope, ? super T, ? super Composer, ? super Integer, Unit> r6) {
        AnonymousClass5 r0 = AnonymousClass5.INSTANCE;
        int r1 = r4.length;
        if (r5 == null) goto L5;
        AnonymousClass6 r2 = new AnonymousClass6(r5, r4);
    L6:
        r3.items(r1, r2, new AnonymousClass7(r0, r4), (Function4) ComposableLambdaKt.composableLambdaInstance(-1781742563, true, new AnonymousClass8(r6, r4)));
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void items$default(LazyListScope r1, Object[] r2, Function1 r3, Function4 r4, int r5, Object r6) {
        AnonymousClass6 r7 = null;
        if ((r5 & 2) == 0) goto L5;
        r3 = null;
    L5:
        AnonymousClass5 r8 = AnonymousClass5.INSTANCE;
        int r0 = r2.length;
        if (r3 == null) goto L8;
        r7 = new AnonymousClass6(r3, r2);
    L8:
        r1.items(r0, r7, new AnonymousClass7(r8, r2), (Function4) ComposableLambdaKt.composableLambdaInstance(-1781742563, true, new AnonymousClass8(r4, r2)));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ <T> void itemsIndexed(LazyListScope r3, T[] r4, Function2<? super Integer, ? super T, ? extends Object> r5, Function5<? super LazyItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> r6) {
        int r0 = r4.length;
        if (r5 == null) goto L5;
        C01546 r1 = new C01546(r5, r4);
    L6:
        r3.items(r0, r1, new LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$2(r4), (Function4) ComposableLambdaKt.composableLambdaInstance(1763000017, true, new C01568(r6, r4)));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void itemsIndexed$default(LazyListScope r1, Object[] r2, Function2 r3, Function5 r4, int r5, Object r6) {
        C01546 r7 = null;
        if ((r5 & 2) == 0) goto L5;
        r3 = null;
    L5:
        int r8 = r2.length;
        if (r3 == null) goto L8;
        r7 = new C01546(r3, r2);
    L8:
        r1.items(r8, r7, new LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$2(r2), (Function4) ComposableLambdaKt.composableLambdaInstance(1763000017, true, new C01568(r4, r2)));
    }
}
