package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nJ\b\u0010\u0012\u001a\u0004\u0018\u00010\nJ\b\u0010\u0013\u001a\u0004\u0018\u00010\nJ\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fJ\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fJ\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\nJ\u0006\u0010\u001a\u001a\u00020\u0003J\u0006\u0010\u001b\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u001dJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/id/android/model/DataBagStack;", C4Constants.LogDomain.DEFAULT, "maxDepth", C4Constants.LogDomain.DEFAULT, "<init>", "(I)V", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "stack", "Lkotlin/collections/ArrayDeque;", "Lcom/disney/id/android/model/DataBag;", "cachedFlattened", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/JSONValue;", "push", C4Constants.LogDomain.DEFAULT, "dataBag", "pop", "peek", "flatten", "flattenAsDictionary", "merged", "mergedAsDictionary", "root", "top", "count", "isEmpty", "clear", C4Constants.LogDomain.DEFAULT, "all", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDataBagStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataBagStack.kt\ncom/disney/id/android/model/DataBagStack\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1#2:172\n463#3:173\n413#3:174\n1252#4,4:175\n*S KotlinDebug\n*F\n+ 1 DataBagStack.kt\ncom/disney/id/android/model/DataBagStack\n*L\n103#1:173\n103#1:174\n103#1:175,4\n*E\n"})
public final class DataBagStack {
    public static final int $stable = 8;

    @Nullable
    private Map<String, ? extends JSONValue> cachedFlattened;

    @NotNull
    private final ReentrantLock lock;
    private final int maxDepth;

    @NotNull
    private final ArrayDeque<DataBag> stack;

    public DataBagStack() {
        this(0, 1, null);
    }

    @NotNull
    public final List<DataBag> all() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return CollectionsKt.toList(this.stack);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void clear() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int size = this.stack.size();
            if (this.stack.size() > 1) {
                DataBag dataBag = (DataBag) this.stack.first();
                this.stack.clear();
                this.stack.addLast(dataBag);
            }
            this.cachedFlattened = null;
            Stumper.Companion.d$default(Stumper.INSTANCE, "DataBagStack", "Cleared stack (removed " + (size - 1) + " items, root retained)", null, null, 12, null);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int count() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.stack.size();
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public final Map<String, JSONValue> flatten() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Map linkedHashMap = this.cachedFlattened;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                Iterator it = this.stack.iterator();
                while (it.hasNext()) {
                    linkedHashMap.putAll(((DataBag) it.next()).getValue());
                }
                this.cachedFlattened = linkedHashMap;
            }
            return linkedHashMap;
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public final Map<String, Object> flattenAsDictionary() {
        Map<String, JSONValue> mapFlatten = flatten();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapFlatten.size()));
        Iterator<T> it = mapFlatten.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((JSONValue) entry.getValue()).toAny());
        }
        return linkedHashMap;
    }

    public final boolean isEmpty() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return this.stack.size() == 1;
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public final Map<String, JSONValue> merged() {
        return flatten();
    }

    @NotNull
    public final Map<String, Object> mergedAsDictionary() {
        return flattenAsDictionary();
    }

    @Nullable
    public final DataBag peek() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return (DataBag) this.stack.lastOrNull();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Nullable
    public final DataBag pop() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            DataBag dataBag = null;
            if (this.stack.size() <= 1) {
                Stumper.Companion.d$default(Stumper.INSTANCE, "DataBagStack", "Cannot pop root, stack size: " + this.stack.size(), null, null, 12, null);
            } else {
                DataBag dataBag2 = (DataBag) this.stack.removeLast();
                this.cachedFlattened = null;
                Stumper.Companion.d$default(Stumper.INSTANCE, "DataBagStack", "Popped frame (stack size: " + this.stack.size() + ")", null, null, 12, null);
                while (this.stack.size() > 1 && ((DataBag) this.stack.last()).getPageStackExempt()) {
                    this.stack.removeLast();
                    this.cachedFlattened = null;
                    Stumper.Companion.d$default(Stumper.INSTANCE, "DataBagStack", "Popped exempt top frame (stack size: " + this.stack.size() + ")", null, null, 12, null);
                }
                dataBag = dataBag2;
            }
            return dataBag;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean push(@NotNull DataBag dataBag) {
        boolean z;
        Intrinsics.checkNotNullParameter(dataBag, "dataBag");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int size = this.stack.size();
            int i = this.maxDepth;
            if (size >= i) {
                Stumper.Companion.w$default(Stumper.INSTANCE, "DataBagStack", "Stack overflow - max depth " + i + " exceeded", null, null, 12, null);
                z = false;
            } else {
                this.stack.addLast(dataBag);
                this.cachedFlattened = null;
                Stumper.Companion.d$default(Stumper.INSTANCE, "DataBagStack", "Pushed DataBag (exempt: " + dataBag.getPageStackExempt() + ", stack size: " + this.stack.size() + ")", null, null, 12, null);
                z = true;
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public final DataBag root() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return (DataBag) this.stack.first();
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public final DataBag top() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return (DataBag) this.stack.last();
        } finally {
            reentrantLock.unlock();
        }
    }

    public DataBagStack(int i) {
        this.maxDepth = i;
        this.lock = new ReentrantLock();
        ArrayDeque<DataBag> arrayDeque = new ArrayDeque<>();
        this.stack = arrayDeque;
        arrayDeque.addLast(new DataBag(null, false, null, 7, null));
    }

    public /* synthetic */ DataBagStack(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 100 : i);
    }
}
