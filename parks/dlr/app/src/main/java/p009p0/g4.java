package p009p0;

import android.view.KeyEvent;
import androidx.camera.core.impl.ImageFormatConstants;
import androidx.core.app.NotificationCompat;
import b1.k1;
import b1.n1;
import b1.n2;
import j3.e3;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import o3.CommitTextCommand;
import o3.DeleteSurroundingTextCommand;
import o3.TextFieldValue;
import o3.i0;
import o3.j;
import o3.m;
import o3.p;
import o3.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r2.c;
import r2.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b+\b\u0001\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u0016*\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u0016*\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J(\u0010*\u001a\u00020\u00162\u0017\u0010)\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0002\b(H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010=R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010R¨\u0006S"}, d2 = {"Lp0/g4;", "", "Lp0/s2;", "state", "Lb1/n1;", "selectionManager", "Lo3/t0;", "value", "", "editable", "singleLine", "Lb1/n2;", "preparedSelectionState", "Lo3/i0;", "offsetMapping", "Lp0/x5;", "undoManager", "Lp0/v1;", "keyCombiner", "Lp0/h2;", "keyMapping", "Lkotlin/Function1;", "", "onValueChange", "Lo3/t;", "imeAction", "<init>", "(Lp0/s2;Lb1/n1;Lo3/t0;ZZLb1/n2;Lo3/i0;Lp0/x5;Lp0/v1;Lp0/h2;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Lo3/j;", "l", "(Ljava/util/List;)V", "m", "(Lo3/j;)V", "Lr2/b;", NotificationCompat.CATEGORY_EVENT, "Lo3/b;", "y", "(Landroid/view/KeyEvent;)Lo3/b;", "Lb1/k1;", "Lkotlin/ExtensionFunctionType;", "block", "n", "(Lkotlin/jvm/functions/Function1;)V", "o", "(Landroid/view/KeyEvent;)Z", "a", "Lp0/s2;", "getState", "()Lp0/s2;", "b", "Lb1/n1;", "getSelectionManager", "()Lb1/n1;", "c", "Lo3/t0;", "getValue", "()Lo3/t0;", "d", "Z", "getEditable", "()Z", "e", "getSingleLine", "f", "Lb1/n2;", "getPreparedSelectionState", "()Lb1/n2;", "g", "Lo3/i0;", "getOffsetMapping", "()Lo3/i0;", "h", "Lp0/x5;", "getUndoManager", "()Lp0/x5;", "i", "Lp0/v1;", "j", "Lp0/h2;", "k", "Lkotlin/jvm/functions/Function1;", "I", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldKeyInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n1#2:275\n*E\n"})
public final class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s2 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n1 selectionManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final TextFieldValue value;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean editable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean singleLine;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final n2 preparedSelectionState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i0 offsetMapping;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final x5 undoManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final v1 keyCombiner;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final h2 keyMapping;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<TextFieldValue, Unit> onValueChange;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final int imeAction;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20546a;

        static {
            int[] iArr = new int[f2.values().length];
            try {
                iArr[f2.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f2.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f2.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f2.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[f2.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[f2.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[f2.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[f2.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[f2.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[f2.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[f2.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[f2.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[f2.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[f2.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[f2.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[f2.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[f2.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[f2.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[f2.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[f2.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[f2.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[f2.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[f2.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[f2.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[f2.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[f2.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[f2.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[f2.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[f2.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[f2.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[f2.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[f2.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[f2.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[f2.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[f2.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[f2.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[f2.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[f2.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[f2.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[f2.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[f2.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[f2.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[f2.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[f2.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[f2.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[f2.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[f2.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[f2.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[f2.CENTER.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            f20546a = iArr;
        }
    }

    public /* synthetic */ g4(s2 s2Var, n1 n1Var, TextFieldValue textFieldValue, boolean z5, boolean z6, n2 n2Var, i0 i0Var, x5 x5Var, v1 v1Var, h2 h2Var, Function1 function1, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(s2Var, n1Var, textFieldValue, z5, z6, n2Var, i0Var, x5Var, v1Var, h2Var, function1, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(TextFieldValue textFieldValue) {
        return Unit.INSTANCE;
    }

    private final void l(List<? extends j> list) {
        m processor = this.state.getProcessor();
        List<? extends j> mutableList = CollectionsKt.toMutableList(list);
        mutableList.add(0, new p());
        this.onValueChange.invoke(processor.b(mutableList));
    }

    private final void m(j jVar) {
        l(CollectionsKt.listOf(jVar));
    }

    private final void n(Function1<? super k1, Unit> block) {
        k1 k1Var = new k1(this.value, this.offsetMapping, this.state.n(), this.preparedSelectionState);
        block.invoke(k1Var);
        if (e3.g(k1Var.getSelection(), this.value.getSelection()) && Intrinsics.areEqual(k1Var.getAnnotatedString(), this.value.getText())) {
            return;
        }
        this.onValueChange.invoke(k1Var.a0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit p(f2 f2Var, g4 g4Var, Ref.BooleanRef booleanRef, k1 k1Var) throws NoWhenBranchMatchedException {
        TextFieldValue textFieldValueG;
        TextFieldValue textFieldValueC;
        switch (f2Var == null ? -1 : a.f20546a[f2Var.ordinal()]) {
            case 1:
                g4Var.selectionManager.A(false);
                return Unit.INSTANCE;
            case 2:
                g4Var.selectionManager.s0();
                return Unit.INSTANCE;
            case 3:
                g4Var.selectionManager.E();
                return Unit.INSTANCE;
            case 4:
                k1Var.b(new Function1() { // from class: p0.y3
                    public final Object invoke(Object obj) {
                        return g4.t((k1) obj);
                    }
                });
                return Unit.INSTANCE;
            case 5:
                k1Var.c(new Function1() { // from class: p0.z3
                    public final Object invoke(Object obj) {
                        return g4.u((k1) obj);
                    }
                });
                return Unit.INSTANCE;
            case 6:
                k1Var.C();
                return Unit.INSTANCE;
            case 7:
                k1Var.K();
                return Unit.INSTANCE;
            case 8:
                k1Var.H();
                return Unit.INSTANCE;
            case NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN /* 9 */:
                k1Var.E();
                return Unit.INSTANCE;
            case 10:
                k1Var.R();
                return Unit.INSTANCE;
            case 11:
                k1Var.A();
                return Unit.INSTANCE;
            case 12:
                k1Var.d0();
                return Unit.INSTANCE;
            case 13:
                k1Var.c0();
                return Unit.INSTANCE;
            case 14:
                k1Var.Q();
                return Unit.INSTANCE;
            case 15:
                k1Var.N();
                return Unit.INSTANCE;
            case 16:
                k1Var.O();
                return Unit.INSTANCE;
            case 17:
                k1Var.P();
                return Unit.INSTANCE;
            case 18:
                k1Var.M();
                return Unit.INSTANCE;
            case 19:
                k1Var.L();
                return Unit.INSTANCE;
            case 20:
                List<j> listZ = k1Var.Z(new Function1() { // from class: p0.a4
                    public final Object invoke(Object obj) {
                        return g4.v((k1) obj);
                    }
                });
                if (listZ != null) {
                    g4Var.l(listZ);
                    Unit unit = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 21:
                List<j> listZ2 = k1Var.Z(new Function1() { // from class: p0.b4
                    public final Object invoke(Object obj) {
                        return g4.w((k1) obj);
                    }
                });
                if (listZ2 != null) {
                    g4Var.l(listZ2);
                    Unit unit2 = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 22:
                List<j> listZ3 = k1Var.Z(new Function1() { // from class: p0.c4
                    public final Object invoke(Object obj) {
                        return g4.x((k1) obj);
                    }
                });
                if (listZ3 != null) {
                    g4Var.l(listZ3);
                    Unit unit3 = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 23:
                List<j> listZ4 = k1Var.Z(new Function1() { // from class: p0.d4
                    public final Object invoke(Object obj) {
                        return g4.q((k1) obj);
                    }
                });
                if (listZ4 != null) {
                    g4Var.l(listZ4);
                    Unit unit4 = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 24:
                List<j> listZ5 = k1Var.Z(new Function1() { // from class: p0.e4
                    public final Object invoke(Object obj) {
                        return g4.r((k1) obj);
                    }
                });
                if (listZ5 != null) {
                    g4Var.l(listZ5);
                    Unit unit5 = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case NotificationCompat.MessagingStyle.MAXIMUM_RETAINED_MESSAGES /* 25 */:
                List<j> listZ6 = k1Var.Z(new Function1() { // from class: p0.f4
                    public final Object invoke(Object obj) {
                        return g4.s((k1) obj);
                    }
                });
                if (listZ6 != null) {
                    g4Var.l(listZ6);
                    Unit unit6 = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 26:
                if (g4Var.singleLine) {
                    booleanRef.element = ((Boolean) g4Var.state.q().invoke(t.j(g4Var.imeAction))).booleanValue();
                } else {
                    g4Var.m(new CommitTextCommand("\n", 1));
                }
                Unit unit7 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 27:
                if (g4Var.singleLine) {
                    booleanRef.element = false;
                } else {
                    g4Var.m(new CommitTextCommand("\t", 1));
                }
                Unit unit8 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 28:
                k1Var.S();
                return Unit.INSTANCE;
            case 29:
                k1Var.B().T();
                return Unit.INSTANCE;
            case 30:
                k1Var.J().T();
                return Unit.INSTANCE;
            case 31:
                k1Var.C().T();
                return Unit.INSTANCE;
            case 32:
                k1Var.K().T();
                return Unit.INSTANCE;
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG /* 33 */:
                k1Var.H().T();
                return Unit.INSTANCE;
            case ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_PRIVATE /* 34 */:
                k1Var.E().T();
                return Unit.INSTANCE;
            case 35:
                k1Var.Q().T();
                return Unit.INSTANCE;
            case 36:
                k1Var.N().T();
                return Unit.INSTANCE;
            case 37:
                k1Var.O().T();
                return Unit.INSTANCE;
            case 38:
                k1Var.P().T();
                return Unit.INSTANCE;
            case 39:
                k1Var.R().T();
                return Unit.INSTANCE;
            case 40:
                k1Var.A().T();
                return Unit.INSTANCE;
            case 41:
                k1Var.d0().T();
                return Unit.INSTANCE;
            case 42:
                k1Var.c0().T();
                return Unit.INSTANCE;
            case 43:
                k1Var.M().T();
                return Unit.INSTANCE;
            case 44:
                k1Var.L().T();
                return Unit.INSTANCE;
            case 45:
                k1Var.d();
                return Unit.INSTANCE;
            case 46:
                x5 x5Var = g4Var.undoManager;
                if (x5Var != null) {
                    x5Var.b(k1Var.a0());
                }
                x5 x5Var2 = g4Var.undoManager;
                if (x5Var2 != null && (textFieldValueG = x5Var2.g()) != null) {
                    g4Var.onValueChange.invoke(textFieldValueG);
                    Unit unit9 = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 47:
                x5 x5Var3 = g4Var.undoManager;
                if (x5Var3 != null && (textFieldValueC = x5Var3.c()) != null) {
                    g4Var.onValueChange.invoke(textFieldValueC);
                    Unit unit10 = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case 48:
                g2.b();
            case 49:
                Unit unit11 = Unit.INSTANCE;
                return Unit.INSTANCE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j q(k1 k1Var) {
        Integer numM = k1Var.m();
        if (numM != null) {
            return new DeleteSurroundingTextCommand(0, numM.intValue() - e3.i(k1Var.getSelection()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j r(k1 k1Var) {
        Integer numI = k1Var.i();
        if (numI == null) {
            return null;
        }
        return new DeleteSurroundingTextCommand(e3.i(k1Var.getSelection()) - numI.intValue(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j s(k1 k1Var) {
        Integer numF = k1Var.f();
        if (numF != null) {
            return new DeleteSurroundingTextCommand(0, numF.intValue() - e3.i(k1Var.getSelection()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(k1 k1Var) {
        k1Var.B();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(k1 k1Var) {
        k1Var.J();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j v(k1 k1Var) {
        int iR = k1Var.r();
        if (iR == -1) {
            return null;
        }
        return new DeleteSurroundingTextCommand(e3.i(k1Var.getSelection()) - iR, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j w(k1 k1Var) {
        int iL = k1Var.l();
        if (iL != -1) {
            return new DeleteSurroundingTextCommand(0, iL - e3.i(k1Var.getSelection()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j x(k1 k1Var) {
        Integer numU = k1Var.u();
        if (numU == null) {
            return null;
        }
        return new DeleteSurroundingTextCommand(e3.i(k1Var.getSelection()) - numU.intValue(), 0);
    }

    private final CommitTextCommand y(KeyEvent event) {
        Integer numA;
        if (i4.a(event) && (numA = this.keyCombiner.a(event)) != null) {
            return new CommitTextCommand(f3.a(new StringBuilder(), numA.intValue()).toString(), 1);
        }
        return null;
    }

    public final boolean o(@NotNull KeyEvent event) {
        final f2 f2VarA;
        CommitTextCommand commitTextCommandY = y(event);
        if (commitTextCommandY != null) {
            if (!this.editable) {
                return false;
            }
            m(commitTextCommandY);
            this.preparedSelectionState.b();
            return true;
        }
        if (!c.e(d.b(event), c.INSTANCE.a()) || (f2VarA = this.keyMapping.a(event)) == null || (f2VarA.getEditsText() && !this.editable)) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        n(new Function1() { // from class: p0.w3
            public final Object invoke(Object obj) {
                return g4.p(f2VarA, this, booleanRef, (k1) obj);
            }
        });
        x5 x5Var = this.undoManager;
        if (x5Var != null) {
            x5Var.a();
        }
        return booleanRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private g4(s2 s2Var, n1 n1Var, TextFieldValue textFieldValue, boolean z5, boolean z6, n2 n2Var, i0 i0Var, x5 x5Var, v1 v1Var, h2 h2Var, Function1<? super TextFieldValue, Unit> function1, int i6) {
        this.state = s2Var;
        this.selectionManager = n1Var;
        this.value = textFieldValue;
        this.editable = z5;
        this.singleLine = z6;
        this.preparedSelectionState = n2Var;
        this.offsetMapping = i0Var;
        this.undoManager = x5Var;
        this.keyCombiner = v1Var;
        this.keyMapping = h2Var;
        this.onValueChange = function1;
        this.imeAction = i6;
    }

    public /* synthetic */ g4(s2 s2Var, n1 n1Var, TextFieldValue textFieldValue, boolean z5, boolean z6, n2 n2Var, i0 i0Var, x5 x5Var, v1 v1Var, h2 h2Var, Function1 function1, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(s2Var, n1Var, (i7 & 4) != 0 ? new TextFieldValue((String) null, 0L, (e3) null, 7, (DefaultConstructorMarker) null) : textFieldValue, (i7 & 8) != 0 ? true : z5, (i7 & 16) != 0 ? false : z6, n2Var, (i7 & 64) != 0 ? i0.INSTANCE.a() : i0Var, (i7 & 128) != 0 ? null : x5Var, v1Var, (i7 & 512) != 0 ? j2.a() : h2Var, (i7 & 1024) != 0 ? new Function1() { // from class: p0.x3
            public final Object invoke(Object obj) {
                return g4.k((TextFieldValue) obj);
            }
        } : function1, i6, null);
    }
}
