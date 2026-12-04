package V6;

import Ka.r;
import Ka.s;
import V6.l;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.fastadapter.R$id;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: FastAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\u0003\b\u0017\u0018\u0000 \u0089\u0001*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00020\u00020\u0005:\u0002MQB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000e2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J-\u0010$\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016¢\u0006\u0004\b$\u0010)J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b,\u0010+J\u0017\u0010-\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b-\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b5\u00104J\u0019\u00106\u001a\u0004\u0018\u00018\u00002\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b2\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000eH\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010;J\u000f\u0010C\u001a\u00020\nH\u0004¢\u0006\u0004\bC\u0010\u0007J\u000f\u0010D\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010\u0007J\u001f\u0010F\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000eH\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000eH\u0016¢\u0006\u0004\bH\u0010GJ+\u0010J\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000e2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010'H\u0017¢\u0006\u0004\bJ\u0010KR \u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR,\u0010W\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160P8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR \u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010\u000bR&\u0010b\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000_\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR*\u0010h\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030d\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000e0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\"\u0010o\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010s\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010j\u001a\u0004\bq\u0010l\"\u0004\br\u0010nR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vRX\u0010\u0081\u0001\u001a6\u0012\u0006\u0012\u0004\u0018\u00010y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010xj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`z8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001RZ\u0010\u0084\u0001\u001a6\u0012\u0006\u0012\u0004\u0018\u00010y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010xj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`z8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b\u0010\u0010|\u001a\u0005\b\u0082\u0001\u0010~\"\u0006\b\u0083\u0001\u0010\u0080\u0001RY\u0010\u0088\u0001\u001a5\u0012\u0004\u0012\u00020y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010xj\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\bC\u0010|\u001a\u0005\b\u0086\u0001\u0010~\"\u0006\b\u0087\u0001\u0010\u0080\u0001RY\u0010\u008b\u0001\u001a5\u0012\u0004\u0012\u00020y\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010xj\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0085\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b8\u0010|\u001a\u0005\b\u0089\u0001\u0010~\"\u0006\b\u008a\u0001\u0010\u0080\u0001Rd\u0010\u0095\u0001\u001a=\u0012\u0004\u0012\u00020y\u0012\u0005\u0012\u00030\u008d\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020.\u0018\u00010\u008c\u0001j\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u008e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R0\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0096\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R)\u0010¤\u0001\u001a\u00030\u009e\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001c\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R+\u0010©\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000¥\u00018\u0016X\u0096\u0004¢\u0006\u0015\n\u0005\b6\u0010¦\u0001\u0012\u0005\b¨\u0001\u0010\u0007\u001a\u0005\b\r\u0010§\u0001R%\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000ª\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bS\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R&\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000¯\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R\"\u0010µ\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000_0^8F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010´\u0001R(\u0010¹\u0001\u001a\u00020.2\u0007\u0010¶\u0001\u001a\u00020.8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b·\u0001\u0010l\"\u0005\b¸\u0001\u0010nR!\u0010¼\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000e0º\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010»\u0001¨\u0006½\u0001"}, d2 = {"LV6/b;", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "Landroidx/recyclerview/widget/RecyclerView$h;", "<init>", "()V", "LV6/c;", "adapter", "Lza/G;", "I", "(LV6/c;)V", "A", "", "index", "k", "(ILV6/c;)LV6/b;", "item", "K", "(LV6/l;)V", "type", "LV6/n;", "J", "(ILV6/n;)V", "y", "(I)LV6/n;", "holder", "p", "(Landroidx/recyclerview/widget/RecyclerView$F;)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "onViewRecycled", "(Landroidx/recyclerview/widget/RecyclerView$F;)V", "onViewDetachedFromWindow", "onViewAttachedToWindow", "", "onFailedToRecycleView", "(Landroidx/recyclerview/widget/RecyclerView$F;)Z", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "q", "(I)LV6/l;", "m", "(I)LV6/c;", "getItemViewType", "(I)I", "", "getItemId", "(I)J", "getItemCount", "()I", "order", "x", "l", "D", "itemCount", "G", "(II)V", "H", "payload", "E", "(IILjava/lang/Object;)V", "Ljava/util/ArrayList;", "a", "Ljava/util/ArrayList;", "adapters", "LV6/o;", "b", "LV6/o;", "r", "()LV6/o;", "setItemVHFactoryCache", "(LV6/o;)V", "itemVHFactoryCache", "Landroid/util/SparseArray;", "c", "Landroid/util/SparseArray;", "adapterSizes", "d", "globalSize", "", "LY6/c;", "e", "Ljava/util/List;", "_eventHooks", "LS/a;", "Ljava/lang/Class;", "LV6/d;", "f", "LS/a;", "extensionsCache", "g", "Z", "getLegacyBindViewMode", "()Z", "setLegacyBindViewMode", "(Z)V", "legacyBindViewMode", "h", "getAttachDefaultListeners", "setAttachDefaultListeners", "attachDefaultListeners", "LV6/p;", "i", "LV6/p;", "logger", "Lkotlin/Function4;", "Landroid/view/View;", "Lcom/mikepenz/fastadapter/ClickListener;", "j", "LKa/r;", "u", "()LKa/r;", "setOnPreClickListener", "(LKa/r;)V", "onPreClickListener", "s", "setOnClickListener", "onClickListener", "Lcom/mikepenz/fastadapter/LongClickListener;", "v", "setOnPreLongClickListener", "onPreLongClickListener", "t", "setOnLongClickListener", "onLongClickListener", "Lkotlin/Function5;", "Landroid/view/MotionEvent;", "Lcom/mikepenz/fastadapter/listeners/TouchListener;", "n", "LKa/s;", "w", "()LKa/s;", "setOnTouchListener", "(LKa/s;)V", "onTouchListener", "LY6/g;", "o", "LY6/g;", "getOnCreateViewHolderListener", "()LY6/g;", "setOnCreateViewHolderListener", "(LY6/g;)V", "onCreateViewHolderListener", "LY6/e;", "LY6/e;", "getOnBindViewHolderListener", "()LY6/e;", "setOnBindViewHolderListener", "(LY6/e;)V", "onBindViewHolderListener", "LY6/a;", "LY6/a;", "()LY6/a;", "getViewClickListener$annotations", "viewClickListener", "LY6/d;", "LY6/d;", "B", "()LY6/d;", "viewLongClickListener", "LY6/i;", "LY6/i;", "C", "()LY6/i;", "viewTouchListener", "()Ljava/util/List;", "eventHooks", "value", "z", "setVerboseLoggingEnabled", "verboseLoggingEnabled", "", "()Ljava/util/Collection;", "extensions", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class b<Item extends l<? extends RecyclerView.F>> extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int globalSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List<Y6.c<? extends Item>> _eventHooks;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean legacyBindViewMode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private r<? super View, ? super V6.c<Item>, ? super Item, ? super Integer, Boolean> onPreClickListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private r<? super View, ? super V6.c<Item>, ? super Item, ? super Integer, Boolean> onClickListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private r<? super View, ? super V6.c<Item>, ? super Item, ? super Integer, Boolean> onPreLongClickListener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private r<? super View, ? super V6.c<Item>, ? super Item, ? super Integer, Boolean> onLongClickListener;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private s<? super View, ? super MotionEvent, ? super V6.c<Item>, ? super Item, ? super Integer, Boolean> onTouchListener;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayList<V6.c<Item>> adapters = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private o<n<?>> itemVHFactoryCache = new Z6.e();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SparseArray<V6.c<Item>> adapterSizes = new SparseArray<>();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final S.a<Class<?>, V6.d<Item>> extensionsCache = new S.a<>();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean attachDefaultListeners = true;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final p logger = new p("FastAdapter");

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Y6.g<Item> onCreateViewHolderListener = new Y6.h();

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Y6.e onBindViewHolderListener = new Y6.f();

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Y6.a<Item> viewClickListener = new c();

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Y6.d<Item> viewLongClickListener = new d();

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Y6.i<Item> viewTouchListener = new e();

    /* JADX INFO: renamed from: V6.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ9\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0006\b\u0001\u0012\u00020\u000b0\nj\u0002`\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0010\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0006\b\u0001\u0012\u00020\u000b0\nj\u0002`\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0017\u001a\u0004\u0018\u00018\u0001\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0006\b\u0001\u0012\u00020\u000b0\nj\u0002`\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u0019\u001a\u0004\u0018\u00018\u0001\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0006\b\u0001\u0012\u00020\u000b0\nj\u0002`\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"LV6/b$a;", "", "<init>", "()V", "Landroid/util/SparseArray;", "sparseArray", "", "key", "b", "(Landroid/util/SparseArray;I)I", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LV6/c;", "adapter", "LV6/b;", "f", "(LV6/c;)LV6/b;", "holder", "c", "(Landroidx/recyclerview/widget/RecyclerView$F;)LV6/b;", "position", "d", "(Landroidx/recyclerview/widget/RecyclerView$F;I)LV6/l;", "e", "(Landroidx/recyclerview/widget/RecyclerView$F;)LV6/l;", "", "TAG", "Ljava/lang/String;", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int b(SparseArray<?> sparseArray, int key) {
            int iIndexOfKey = sparseArray.indexOfKey(key);
            return iIndexOfKey < 0 ? (~iIndexOfKey) - 1 : iIndexOfKey;
        }

        public final <Item extends l<? extends RecyclerView.F>> b<Item> c(RecyclerView.F holder) {
            View view;
            Object tag = (holder == null || (view = holder.itemView) == null) ? null : view.getTag(R$id.fastadapter_item_adapter);
            return (b) (tag instanceof b ? tag : null);
        }

        public final <Item extends l<? extends RecyclerView.F>> Item d(RecyclerView.F holder, int position) {
            b<Item> bVarC = c(holder);
            if (bVarC != null) {
                return (Item) bVarC.q(position);
            }
            return null;
        }

        public final <Item extends l<? extends RecyclerView.F>> Item e(RecyclerView.F holder) {
            View view;
            Object tag = (holder == null || (view = holder.itemView) == null) ? null : view.getTag(R$id.fastadapter_item);
            return (Item) (tag instanceof l ? tag : null);
        }

        public final <Item extends l<? extends RecyclerView.F>> b<Item> f(V6.c<Item> adapter) {
            t.f(adapter, "adapter");
            b<Item> bVar = new b<>();
            bVar.k(0, adapter);
            return bVar;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: V6.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\u00020\u0002J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LV6/b$b;", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "item", "", "", "payloads", "Lza/G;", "f", "(LV6/l;Ljava/util/List;)V", "i", "(LV6/l;)V", "e", "g", "", "h", "(LV6/l;)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static abstract class AbstractC0039b<Item extends l<? extends RecyclerView.F>> extends RecyclerView.F {
        public void e(Item item) {
            t.f(item, "item");
        }

        public abstract void f(Item item, List<? extends Object> payloads);

        public void g(Item item) {
            t.f(item, "item");
        }

        public boolean h(Item item) {
            t.f(item, "item");
            return false;
        }

        public abstract void i(Item item);
    }

    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J5\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"V6/b$c", "LY6/a;", "Landroid/view/View;", "v", "", "position", "LV6/b;", "fastAdapter", "item", "Lza/G;", "c", "(Landroid/view/View;ILV6/b;LV6/l;)V", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static final class c extends Y6.a<Item> {
        c() {
        }

        @Override // Y6.a
        public void c(View v, int position, b<Item> fastAdapter, Item item) {
            V6.c<Item> cVarM;
            r<View, V6.c<Item>, Item, Integer, Boolean> rVarS;
            r<View, V6.c<Item>, Item, Integer, Boolean> rVarB;
            r<View, V6.c<Item>, Item, Integer, Boolean> rVarA;
            t.f(v, "v");
            t.f(fastAdapter, "fastAdapter");
            t.f(item, "item");
            if (item.getIsEnabled() && (cVarM = fastAdapter.m(position)) != null) {
                boolean z = item instanceof h;
                h hVar = (h) (!z ? null : item);
                if (hVar == null || (rVarA = hVar.a()) == null || !((Boolean) rVarA.invoke(v, cVarM, item, Integer.valueOf(position))).booleanValue()) {
                    r<View, V6.c<Item>, Item, Integer, Boolean> rVarU = fastAdapter.u();
                    if (rVarU == null || !((Boolean) rVarU.invoke(v, cVarM, item, Integer.valueOf(position))).booleanValue()) {
                        Iterator it = ((b) fastAdapter).extensionsCache.values().iterator();
                        while (it.hasNext()) {
                            if (((V6.d) it.next()).f(v, position, fastAdapter, item)) {
                                return;
                            }
                        }
                        h hVar2 = (h) (z ? item : null);
                        if ((hVar2 == null || (rVarB = hVar2.b()) == null || !((Boolean) rVarB.invoke(v, cVarM, item, Integer.valueOf(position))).booleanValue()) && (rVarS = fastAdapter.s()) != null) {
                            ((Boolean) rVarS.invoke(v, cVarM, item, Integer.valueOf(position))).booleanValue();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J5\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"V6/b$d", "LY6/d;", "Landroid/view/View;", "v", "", "position", "LV6/b;", "fastAdapter", "item", "", "c", "(Landroid/view/View;ILV6/b;LV6/l;)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static final class d extends Y6.d<Item> {
        d() {
        }

        @Override // Y6.d
        public boolean c(View v, int position, b<Item> fastAdapter, Item item) {
            V6.c<Item> cVarM;
            t.f(v, "v");
            t.f(fastAdapter, "fastAdapter");
            t.f(item, "item");
            if (item.getIsEnabled() && (cVarM = fastAdapter.m(position)) != null) {
                r<View, V6.c<Item>, Item, Integer, Boolean> rVarV = fastAdapter.v();
                if (rVarV != null && ((Boolean) rVarV.invoke(v, cVarM, item, Integer.valueOf(position))).booleanValue()) {
                    return true;
                }
                Iterator it = ((b) fastAdapter).extensionsCache.values().iterator();
                while (it.hasNext()) {
                    if (((V6.d) it.next()).b(v, position, fastAdapter, item)) {
                        return true;
                    }
                }
                r<View, V6.c<Item>, Item, Integer, Boolean> rVarT = fastAdapter.t();
                if (rVarT != null && ((Boolean) rVarT.invoke(v, cVarM, item, Integer.valueOf(position))).booleanValue()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: FastAdapter.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J=\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"V6/b$e", "LY6/i;", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", "event", "", "position", "LV6/b;", "fastAdapter", "item", "", "c", "(Landroid/view/View;Landroid/view/MotionEvent;ILV6/b;LV6/l;)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
    public static final class e extends Y6.i<Item> {
        e() {
        }

        @Override // Y6.i
        public boolean c(View v, MotionEvent event, int position, b<Item> fastAdapter, Item item) {
            V6.c<Item> cVarM;
            s<View, MotionEvent, V6.c<Item>, Item, Integer, Boolean> sVarW;
            t.f(v, "v");
            t.f(event, "event");
            t.f(fastAdapter, "fastAdapter");
            t.f(item, "item");
            Iterator it = ((b) fastAdapter).extensionsCache.values().iterator();
            while (it.hasNext()) {
                View view = v;
                MotionEvent motionEvent = event;
                int i = position;
                b<Item> bVar = fastAdapter;
                Item item2 = item;
                if (((V6.d) it.next()).h(view, motionEvent, i, bVar, item2)) {
                    return true;
                }
                v = view;
                event = motionEvent;
                position = i;
                fastAdapter = bVar;
                item = item2;
            }
            int i2 = position;
            b<Item> bVar2 = fastAdapter;
            return (bVar2.w() == null || (cVarM = bVar2.m(i2)) == null || (sVarW = bVar2.w()) == null || !((Boolean) sVarW.invoke(v, event, cVarM, item, Integer.valueOf(i2))).booleanValue()) ? false : true;
        }
    }

    public b() {
        setHasStableIds(true);
    }

    public static /* synthetic */ void F(b bVar, int i, int i2, Object obj, int i3, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyAdapterItemRangeChanged");
        }
        if ((i3 & 4) != 0) {
            obj = null;
        }
        bVar.E(i, i2, obj);
    }

    private final void I(V6.c<Item> adapter) {
        adapter.c(this);
        int i = 0;
        for (Object obj : this.adapters) {
            int i2 = i + 1;
            if (i < 0) {
                q.u();
            }
            ((V6.c) obj).a(i);
            i = i2;
        }
        l();
    }

    public Y6.a<Item> A() {
        return this.viewClickListener;
    }

    public Y6.d<Item> B() {
        return this.viewLongClickListener;
    }

    public Y6.i<Item> C() {
        return this.viewTouchListener;
    }

    public void D() {
        Iterator it = this.extensionsCache.values().iterator();
        while (it.hasNext()) {
            ((V6.d) it.next()).e();
        }
        l();
        notifyDataSetChanged();
    }

    public void E(int position, int itemCount, Object payload) {
        Iterator it = this.extensionsCache.values().iterator();
        while (it.hasNext()) {
            ((V6.d) it.next()).g(position, itemCount, payload);
        }
        if (payload == null) {
            notifyItemRangeChanged(position, itemCount);
        } else {
            notifyItemRangeChanged(position, itemCount, payload);
        }
    }

    public void G(int position, int itemCount) {
        Iterator it = this.extensionsCache.values().iterator();
        while (it.hasNext()) {
            ((V6.d) it.next()).a(position, itemCount);
        }
        l();
        notifyItemRangeInserted(position, itemCount);
    }

    public void H(int position, int itemCount) {
        Iterator it = this.extensionsCache.values().iterator();
        while (it.hasNext()) {
            ((V6.d) it.next()).i(position, itemCount);
        }
        l();
        notifyItemRangeRemoved(position, itemCount);
    }

    public final void J(int type, n<?> item) {
        t.f(item, "item");
        r().a(type, item);
    }

    public final void K(Item item) {
        t.f(item, "item");
        if (item instanceof n) {
            J(item.getType(), (n) item);
            return;
        }
        n<?> nVarD = item.d();
        if (nVarD != null) {
            J(item.getType(), nVarD);
        }
    }

    /* JADX INFO: renamed from: getItemCount, reason: from getter */
    public int getGlobalSize() {
        return this.globalSize;
    }

    public long getItemId(int position) {
        l lVarQ = q(position);
        return lVarQ != null ? lVarQ.getIdentifier() : super.getItemId(position);
    }

    public int getItemViewType(int position) {
        l lVarQ = q(position);
        if (lVarQ == null) {
            return super.getItemViewType(position);
        }
        if (!r().b(lVarQ.getType())) {
            K(lVarQ);
        }
        return lVarQ.getType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <A extends V6.c<Item>> b<Item> k(int index, A adapter) {
        t.f(adapter, "adapter");
        this.adapters.add(index, adapter);
        I(adapter);
        return this;
    }

    protected final void l() {
        this.adapterSizes.clear();
        int iB = 0;
        for (V6.c<Item> cVar : this.adapters) {
            if (cVar.b() > 0) {
                this.adapterSizes.append(iB, cVar);
                iB += cVar.b();
            }
        }
        if (iB == 0 && this.adapters.size() > 0) {
            this.adapterSizes.append(0, this.adapters.get(0));
        }
        this.globalSize = iB;
    }

    public V6.c<Item> m(int position) {
        if (position < 0 || position >= this.globalSize) {
            return null;
        }
        this.logger.b("getAdapter");
        SparseArray<V6.c<Item>> sparseArray = this.adapterSizes;
        return sparseArray.valueAt(INSTANCE.b(sparseArray, position));
    }

    public final List<Y6.c<? extends Item>> n() {
        List<Y6.c<? extends Item>> list = this._eventHooks;
        if (list != null) {
            return list;
        }
        LinkedList linkedList = new LinkedList();
        this._eventHooks = linkedList;
        return linkedList;
    }

    public final Collection<V6.d<Item>> o() {
        Collection<V6.d<Item>> collectionValues = this.extensionsCache.values();
        t.e(collectionValues, "extensionsCache.values");
        return collectionValues;
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        t.f(recyclerView, "recyclerView");
        this.logger.b("onAttachedToRecyclerView");
        super.onAttachedToRecyclerView(recyclerView);
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        t.f(holder, "holder");
        if (this.legacyBindViewMode) {
            if (z()) {
                Log.v("FastAdapter", "onBindViewHolderLegacy: " + position + "/" + holder.getItemViewType() + " isLegacy: true");
            }
            holder.itemView.setTag(R$id.fastadapter_item_adapter, this);
            Y6.e eVar = this.onBindViewHolderListener;
            List<? extends Object> list = Collections.EMPTY_LIST;
            t.e(list, "Collections.emptyList()");
            eVar.a(holder, position, list);
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        t.f(parent, "parent");
        this.logger.b("onCreateViewHolder: " + viewType);
        n<?> nVarY = y(viewType);
        RecyclerView.F fA = this.onCreateViewHolderListener.a(this, parent, viewType, nVarY);
        fA.itemView.setTag(R$id.fastadapter_item_adapter, this);
        if (this.attachDefaultListeners) {
            Y6.a<Item> aVarA = A();
            View view = fA.itemView;
            t.e(view, "holder.itemView");
            Z6.f.a(aVarA, fA, view);
            Y6.d<Item> dVarB = B();
            View view2 = fA.itemView;
            t.e(view2, "holder.itemView");
            Z6.f.a(dVarB, fA, view2);
            Y6.i<Item> iVarC = C();
            View view3 = fA.itemView;
            t.e(view3, "holder.itemView");
            Z6.f.a(iVarC, fA, view3);
        }
        return this.onCreateViewHolderListener.b(this, fA, nVarY);
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        t.f(recyclerView, "recyclerView");
        this.logger.b("onDetachedFromRecyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
    }

    public boolean onFailedToRecycleView(RecyclerView.F holder) {
        t.f(holder, "holder");
        this.logger.b("onFailedToRecycleView: " + holder.getItemViewType());
        return this.onBindViewHolderListener.b(holder, holder.getAdapterPosition()) || super.onFailedToRecycleView(holder);
    }

    public void onViewAttachedToWindow(RecyclerView.F holder) {
        t.f(holder, "holder");
        this.logger.b("onViewAttachedToWindow: " + holder.getItemViewType());
        super.onViewAttachedToWindow(holder);
        this.onBindViewHolderListener.e(holder, holder.getAdapterPosition());
    }

    public void onViewDetachedFromWindow(RecyclerView.F holder) {
        t.f(holder, "holder");
        this.logger.b("onViewDetachedFromWindow: " + holder.getItemViewType());
        super.onViewDetachedFromWindow(holder);
        this.onBindViewHolderListener.d(holder, holder.getAdapterPosition());
    }

    public void onViewRecycled(RecyclerView.F holder) {
        t.f(holder, "holder");
        this.logger.b("onViewRecycled: " + holder.getItemViewType());
        super.onViewRecycled(holder);
        this.onBindViewHolderListener.c(holder, holder.getAdapterPosition());
    }

    public int p(RecyclerView.F holder) {
        t.f(holder, "holder");
        return holder.getAdapterPosition();
    }

    public Item q(int position) {
        if (position < 0 || position >= this.globalSize) {
            return null;
        }
        int iB = INSTANCE.b(this.adapterSizes, position);
        return (Item) this.adapterSizes.valueAt(iB).d(position - this.adapterSizes.keyAt(iB));
    }

    public o<n<?>> r() {
        return this.itemVHFactoryCache;
    }

    public final r<View, V6.c<Item>, Item, Integer, Boolean> s() {
        return this.onClickListener;
    }

    public final r<View, V6.c<Item>, Item, Integer, Boolean> t() {
        return this.onLongClickListener;
    }

    public final r<View, V6.c<Item>, Item, Integer, Boolean> u() {
        return this.onPreClickListener;
    }

    public final r<View, V6.c<Item>, Item, Integer, Boolean> v() {
        return this.onPreLongClickListener;
    }

    public final s<View, MotionEvent, V6.c<Item>, Item, Integer, Boolean> w() {
        return this.onTouchListener;
    }

    public int x(int order) {
        if (this.globalSize == 0) {
            return 0;
        }
        int iMin = Math.min(order, this.adapters.size());
        int iB = 0;
        for (int i = 0; i < iMin; i++) {
            iB += this.adapters.get(i).b();
        }
        return iB;
    }

    public final n<?> y(int type) {
        return r().get(type);
    }

    public final boolean z() {
        return this.logger.getIsEnabled();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position, List<? extends Object> payloads) {
        t.f(holder, "holder");
        t.f(payloads, "payloads");
        if (!this.legacyBindViewMode) {
            if (z()) {
                Log.v("FastAdapter", "onBindViewHolder: " + position + "/" + holder.getItemViewType() + " isLegacy: false");
            }
            holder.itemView.setTag(R$id.fastadapter_item_adapter, this);
            this.onBindViewHolderListener.a(holder, position, payloads);
        }
        super.onBindViewHolder(holder, position, payloads);
    }
}
