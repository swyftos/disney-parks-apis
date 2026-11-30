package n1;

import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingToken;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import java.text.BreakIterator;
import java.text.StringCharacterIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l2.a;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x1.d0;
import x1.e;
import x1.z;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u0000 ?2\u00020\u0001:\u0002\u0019\u0014B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R+\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0005R/\u0010%\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R+\u0010,\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020&8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u00102\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u00108\u001a\u0002032\u0006\u0010\u0018\u001a\u0002038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010 \u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010<\u001a\u00020&8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00109\u001a\u0004\b:\u0010)\"\u0004\b;\u0010+R\u0014\u0010>\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010)R\u0011\u0010@\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b?\u0010\u0017R\u0011\u0010B\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\bA\u0010)R\u0011\u0010E\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcl0/i1;", "", "", "initialIndex", "<init>", "(I)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;", "payload", "", "u", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$MessagePayload;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload;", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$StreamingTokenPayload;)V", "t", "()Ljava/lang/Integer;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "entry", "v", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Lcl0/i1;", "a", "I", "getInitialIndex", "()I", "<set-?>", "b", "Ln1/z1;", "g", "p", "currentIndex", "", "c", "Ln1/b2;", "j", "()Ljava/lang/String;", "r", "(Ljava/lang/String;)V", TextBundle.TEXT_ENTRY, "", "d", "n", "()Z", "q", "(Z)V", "isStreamingTokenSource", "Ljava/text/BreakIterator;", "e", "Ljava/text/BreakIterator;", "f", "()Ljava/text/BreakIterator;", "breakIterator", "Lcl0/i1$b;", "k", "()Lcl0/i1$b;", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "(Lcl0/i1$b;)V", "visibility", "Z", "l", "setWasRevised", "wasRevised", "o", "isTextNotBlank", "h", "lastIndex", "m", "isFinished", "i", "(Ln1/m;I)Ljava/lang/String;", "streamedText", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStreamingTextAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamingTextAnimation.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/StreamingState\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,199:1\n78#2:200\n111#2,2:201\n85#3:203\n117#3,2:204\n85#3:206\n117#3,2:207\n85#3:209\n117#3,2:210\n*S KotlinDebug\n*F\n+ 1 StreamingTextAnimation.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/StreamingState\n*L\n74#1:200\n74#1:201,2\n76#1:203\n76#1:204,2\n78#1:206\n78#1:207,2\n92#1:209\n92#1:210,2\n*E\n"})
public final class i1 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    @NotNull
    private static final z<i1, ?> j = e.c(new Function2() { // from class: cl0.g1
        public final Object invoke(Object obj, Object obj2) {
            return i1.c((d0) obj, (i1) obj2);
        }
    }, new Function1() { // from class: cl0.h1
        public final Object invoke(Object obj) {
            return i1.d((Map) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int initialIndex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final z1 currentIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final b2 text;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final b2 isStreamingTokenSource;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final BreakIterator breakIterator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final b2 visibility;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean wasRevised;

    /* JADX INFO: renamed from: cl0.i1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcl0/i1$a;", "", "<init>", "()V", "Lx1/z;", "Lcl0/i1;", "Saver", "Lx1/z;", "a", "()Lx1/z;", "", "STREAMING_RATE", "J", "", "EXIT_DURATION", "I", "ENTER_DURATION", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z<i1, ?> a() {
            return i1.j;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcl0/i1$b;", "", "<init>", "(Ljava/lang/String;I)V", "HIDDEN", "INVALID", "VISIBLE", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum b {
        HIDDEN,
        INVALID,
        VISIBLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    public i1() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map c(d0 d0Var, i1 i1Var) {
        Intrinsics.checkNotNullParameter(d0Var, "$this$mapSaver");
        Intrinsics.checkNotNullParameter(i1Var, "it");
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("currentIndex", Integer.valueOf(i1Var.g())), TuplesKt.to(TextBundle.TEXT_ENTRY, i1Var.j()), TuplesKt.to("isStreamingTokenSource", Boolean.valueOf(i1Var.n()))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i1 d(Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        try {
            Object obj = map.get("currentIndex");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            i1 i1Var = new i1(((Integer) obj).intValue());
            i1Var.r((String) map.get(TextBundle.TEXT_ENTRY));
            Object obj2 = map.get("isStreamingTokenSource");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            i1Var.q(((Boolean) obj2).booleanValue());
            return i1Var;
        } catch (Exception unused) {
            return null;
        }
    }

    private final boolean o() {
        String strJ = j();
        return strJ != null && (StringsKt.isBlank(strJ) ^ true);
    }

    private final void q(boolean z) {
        this.isStreamingTokenSource.setValue(Boolean.valueOf(z));
    }

    private final void s(b bVar) {
        this.visibility.setValue(bVar);
    }

    private final Integer t() {
        String strJ = j();
        if (strJ == null) {
            return null;
        }
        this.breakIterator.setText(new StringCharacterIterator(strJ));
        return Integer.valueOf(a.a(this.breakIterator, g()));
    }

    private final void u(EntryPayload.MessagePayload payload) {
        StaticContentFormat.TextFormat content = payload.getAbstractMessage().getContent();
        if (content instanceof StaticContentFormat.TextFormat) {
            r(content.getText());
            Boolean wasRevised = payload.getWasRevised();
            this.wasRevised = wasRevised != null ? wasRevised.booleanValue() : false;
            q(false);
            s(o() ? b.VISIBLE : b.HIDDEN);
            t();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void w(EntryPayload.StreamingTokenPayload payload) throws NoWhenBranchMatchedException {
        b bVar;
        r(payload.getText());
        q(true);
        StreamingToken streamingToken = payload.getStreamingToken();
        if (streamingToken instanceof StreamingToken.MessageStreamingToken) {
            bVar = o() ? b.VISIBLE : b.HIDDEN;
        } else {
            if (!(streamingToken instanceof StreamingToken.StreamingTokenValidation)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = payload.getStreamingToken().getBatchNumber() == 1 ? b.INVALID : b.HIDDEN;
        }
        s(bVar);
        t();
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final BreakIterator getBreakIterator() {
        return this.breakIterator;
    }

    public final int g() {
        return this.currentIndex.c();
    }

    public final int h() {
        return this.breakIterator.getText().getEndIndex();
    }

    @JvmName(name = "getStreamedText")
    @NotNull
    public final String i(@Nullable m mVar, int i2) {
        if (w.P()) {
            w.Y(-491391926, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.StreamingState.<get-streamedText> (StreamingTextAnimation.kt:95)");
        }
        String strF = k1.f(this, 30L, null, mVar, (i2 & 14) | 48, 4);
        if (w.P()) {
            w.X();
        }
        return strF;
    }

    @Nullable
    public final String j() {
        return (String) this.text.getValue();
    }

    @NotNull
    public final b k() {
        return (b) this.visibility.getValue();
    }

    public final boolean l() {
        return this.wasRevised && m();
    }

    public final boolean m() {
        return (!n() && g() == 0) || g() == h();
    }

    public final boolean n() {
        return ((Boolean) this.isStreamingTokenSource.getValue()).booleanValue();
    }

    public final void p(int i2) {
        this.currentIndex.f(i2);
    }

    public final void r(@Nullable String str) {
        this.text.setValue(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final i1 v(@NotNull ConversationEntry entry) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(entry, "entry");
        EntryPayload payload = entry.getPayload();
        if (payload instanceof EntryPayload.MessagePayload) {
            u((EntryPayload.MessagePayload) payload);
            return this;
        }
        if (payload instanceof EntryPayload.StreamingTokenPayload) {
            w((EntryPayload.StreamingTokenPayload) payload);
        }
        return this;
    }

    public i1(int i2) {
        this.initialIndex = i2;
        this.currentIndex = e4.a(i2);
        this.text = j4.i((Object) null, (i4) null, 2, (Object) null);
        this.isStreamingTokenSource = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
        BreakIterator wordInstance = BreakIterator.getWordInstance();
        Intrinsics.checkNotNullExpressionValue(wordInstance, "getWordInstance(...)");
        this.breakIterator = wordInstance;
        this.visibility = j4.i(b.HIDDEN, (i4) null, 2, (Object) null);
    }

    public /* synthetic */ i1(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2);
    }
}
