package po0;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import il0.o;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import l2.g;
import nk0.a;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0001\u0018\u0000 A2\u00020\u0001:\u0001\u0012B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\nJ\u0015\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R(\u0010/\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010\u001d0,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R+\u00105\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020!\u0012\u0006\u0012\u0004\u0018\u00010\u001d0,008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00050+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010.R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0005008\u0006¢\u0006\f\n\u0004\b8\u00102\u001a\u0004\b9\u00104R#\u0010@\u001a\b\u0012\u0004\u0012\u00020;008\u0006¢\u0006\u0012\n\u0004\b<\u00102\u0012\u0004\b>\u0010?\u001a\u0004\b=\u00104¨\u0006B"}, d2 = {"Lhl0/k;", "Landroidx/lifecycle/r1;", "Lnk0/a;", "chatFeedEntry", "Lkotlin/Function0;", "", "submitForm", "<init>", "(Lnk0/a;Lkotlin/jvm/functions/Function0;)V", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "()Z", "x", "z", "A", "Lil0/o;", "direction", "y", "(Lil0/o;)Z", "a", "Lkotlin/jvm/functions/Function0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "formMessage", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$InputsFormat;", "c", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/FormFormat$InputsFormat;", "formContent", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "d", "Ljava/util/List;", "sections", "", "e", "I", "totalSections", "", "f", "Ljava/lang/String;", "v", "()Ljava/lang/String;", "formTitle", "Lpo0/d0;", "Lkotlin/Pair;", "g", "Lpo0/d0;", "_currentSection", "Lkotlinx/coroutines/flow/StateFlow;", "h", "Lkotlinx/coroutines/flow/StateFlow;", "t", "()Lkotlinx/coroutines/flow/StateFlow;", "currentSection", "i", "_displayLeaveScreen", "j", "u", "displayLeaveScreen", "", "k", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "getProgress$annotations", "()V", "progress", "l", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormMessageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormMessageViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/form/FormMessageViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1#2:122\n360#3,7:123\n*S KotlinDebug\n*F\n+ 1 FormMessageViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/form/FormMessageViewModel\n*L\n87#1:123,7\n*E\n"})
public final class k extends r1 {
    public static final int m = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Function0<Boolean> submitForm;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final Message.FormMessage formMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final FormFormat.InputsFormat formContent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final List<InputSection> sections;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int totalSections;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final String formTitle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final d0<Pair<Integer, InputSection>> _currentSection;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Pair<Integer, InputSection>> currentSection;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final d0<Boolean> _displayLeaveScreen;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Boolean> displayLeaveScreen;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final StateFlow<Float> progress;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.CancelLeave.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.Leave.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.Back.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o.Next.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[o.Submit.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: hl0.k$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lpo0/j;", "", "Lkotlin/Pair;", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "section", "", "<anonymous>", "(Lpo0/j;Lkotlin/Pair;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.form.FormMessageViewModel$progress$1", f = "FormMessageViewModel.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFormMessageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormMessageViewModel.kt\ncom/salesforce/android/smi/ui/internal/screens/form/FormMessageViewModel$progress$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
    static final class j extends SuspendLambda implements Function3<po0.j<? super Float>, Pair<? extends Integer, ? extends InputSection>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        /* synthetic */ Object q;

        j(Continuation<? super j> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(po0.j<? super Float> jVar, Pair<Integer, ? extends InputSection> pair, Continuation<? super Unit> continuation) {
            j jVar2 = k.this.new j(continuation);
            jVar2.p = jVar;
            jVar2.q = pair;
            return jVar2.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            float fFloatValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.j jVar = (po0.j) this.p;
                Pair pair = (Pair) this.q;
                Integer numBoxInt = Boxing.boxInt(k.this.totalSections);
                if (numBoxInt.intValue() <= 0) {
                    numBoxInt = null;
                }
                if (numBoxInt != null) {
                    fFloatValue = ((Number) pair.getFirst()).floatValue() / numBoxInt.intValue();
                } else {
                    fFloatValue = 0.0f;
                }
                Float fBoxFloat = Boxing.boxFloat(fFloatValue);
                this.p = null;
                this.o = 1;
                if (jVar.emit(fBoxFloat, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public k(@NotNull a aVar, @NotNull Function0<Boolean> function0) {
        TitleItem.DefaultTitleItem formTitle;
        String title;
        Intrinsics.checkNotNullParameter(aVar, "chatFeedEntry");
        Intrinsics.checkNotNullParameter(function0, "submitForm");
        this.submitForm = function0;
        ok0.a.b bVar = aVar instanceof ok0.a.b ? (ok0.a.b) aVar : null;
        Message messageE = bVar != null ? g.e(bVar) : null;
        Message.FormMessage formMessage = messageE instanceof Message.FormMessage ? (Message.FormMessage) messageE : null;
        this.formMessage = formMessage;
        FormFormat content = formMessage != null ? formMessage.getContent() : null;
        FormFormat.InputsFormat inputsFormat = content instanceof FormFormat.InputsFormat ? (FormFormat.InputsFormat) content : null;
        this.formContent = inputsFormat;
        List<InputSection> sections = inputsFormat != null ? inputsFormat.getSections() : null;
        this.sections = sections;
        this.totalSections = sections != null ? sections.size() - 1 : 0;
        this.formTitle = (inputsFormat == null || (formTitle = inputsFormat.getFormTitle()) == null || (title = formTitle.getTitle()) == null) ? "" : title;
        d0<Pair<Integer, InputSection>> d0VarA = s0.a(new Pair(0, sections != null ? (InputSection) CollectionsKt.firstOrNull(sections) : null));
        this._currentSection = d0VarA;
        StateFlow<Pair<Integer, InputSection>> stateFlowC = po0.k.c(d0VarA);
        this.currentSection = stateFlowC;
        d0<Boolean> d0VarA2 = s0.a(Boolean.FALSE);
        this._displayLeaveScreen = d0VarA2;
        this.displayLeaveScreen = po0.k.c(d0VarA2);
        this.progress = po0.k.e0(po0.k.h0(stateFlowC, new j(null)), s1.a(this), n0.a.c(), Float.valueOf(0.0f));
    }

    private final boolean A() {
        if (((Number) ((Pair) this._currentSection.getValue()).getFirst()).intValue() == 0) {
            return x();
        }
        Integer numValueOf = Integer.valueOf(((Number) ((Pair) this._currentSection.getValue()).getFirst()).intValue() - 1);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        d0<Pair<Integer, InputSection>> d0Var = this._currentSection;
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        List<InputSection> list = this.sections;
        d0Var.setValue(new Pair(numValueOf2, list != null ? (InputSection) CollectionsKt.getOrNull(list, iIntValue) : null));
        return true;
    }

    private final boolean s() {
        this._displayLeaveScreen.setValue(Boolean.FALSE);
        return true;
    }

    private final boolean x() {
        Boolean bool = (Boolean) this._displayLeaveScreen.getValue();
        if (!bool.booleanValue()) {
            this._displayLeaveScreen.setValue(Boolean.TRUE);
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005c A[PHI: r0
  0x005c: PHI (r0v20 java.lang.Integer) = (r0v7 java.lang.Integer), (r0v16 java.lang.Integer) binds: [B:31:0x005a, B:36:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    private final boolean z() {
        Integer numValueOf;
        int iIntValue;
        String nextSectionInputId;
        List<InputSection> list;
        Input input;
        Object second = ((Pair) this._currentSection.getValue()).getSecond();
        InputSection.SingleInputSection singleInputSection = second instanceof InputSection.SingleInputSection ? (InputSection.SingleInputSection) second : null;
        if (singleInputSection == null || (nextSectionInputId = singleInputSection.getNextSectionInputId()) == null || (list = this.sections) == null) {
            numValueOf = null;
        } else {
            Iterator<InputSection> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                InputSection.SingleInputSection singleInputSection2 = (InputSection) it.next();
                InputSection.SingleInputSection singleInputSection3 = singleInputSection2 instanceof InputSection.SingleInputSection ? singleInputSection2 : null;
                if (Intrinsics.areEqual((singleInputSection3 == null || (input = singleInputSection3.getInput()) == null) ? null : input.getId(), nextSectionInputId)) {
                    break;
                }
                i++;
            }
            numValueOf = Integer.valueOf(i);
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            numValueOf = Integer.valueOf(((Number) ((Pair) this._currentSection.getValue()).getFirst()).intValue() + 1);
            int iIntValue2 = numValueOf.intValue();
            int i2 = this.totalSections;
            if (iIntValue2 > i2) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = i2;
            }
        }
        d0<Pair<Integer, InputSection>> d0Var = this._currentSection;
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        List<InputSection> list2 = this.sections;
        d0Var.setValue(new Pair(numValueOf2, list2 != null ? (InputSection) CollectionsKt.getOrNull(list2, iIntValue) : null));
        return true;
    }

    @NotNull
    public final StateFlow<Pair<Integer, InputSection>> t() {
        return this.currentSection;
    }

    @NotNull
    public final StateFlow<Boolean> u() {
        return this.displayLeaveScreen;
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getFormTitle() {
        return this.formTitle;
    }

    @NotNull
    public final StateFlow<Float> w() {
        return this.progress;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean y(@NotNull o direction) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(direction, "direction");
        int i = b.a[direction.ordinal()];
        if (i == 1) {
            return s();
        }
        if (i == 2) {
            return x();
        }
        if (i == 3) {
            return A();
        }
        if (i == 4) {
            return z();
        }
        if (i == 5) {
            return ((Boolean) this.submitForm.invoke()).booleanValue();
        }
        throw new NoWhenBranchMatchedException();
    }
}
