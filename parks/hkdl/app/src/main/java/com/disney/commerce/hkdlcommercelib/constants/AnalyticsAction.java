package com.disney.commerce.hkdlcommercelib.constants;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\b\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", C4Constants.LogDomain.DEFAULT, "value", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MyBasketClearAll", "MyBasketDelete", "MyBasketUpdateItem", "CancelBasketClear", "ContinueBasketClear", "EnhanceMealPlus", "EnhanceMealSelect", "LinkTableNow", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$CancelBasketClear;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$ContinueBasketClear;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$EnhanceMealPlus;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$EnhanceMealSelect;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$LinkTableNow;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$MyBasketClearAll;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$MyBasketDelete;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$MyBasketUpdateItem;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class AnalyticsAction {
    public static final int $stable = 0;
    private final String value;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$CancelBasketClear;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class CancelBasketClear extends AnalyticsAction {
        public static final int $stable = 0;
        public static final CancelBasketClear INSTANCE = new CancelBasketClear();

        private CancelBasketClear() {
            super("cancelBasketClear", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$ContinueBasketClear;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ContinueBasketClear extends AnalyticsAction {
        public static final int $stable = 0;
        public static final ContinueBasketClear INSTANCE = new ContinueBasketClear();

        private ContinueBasketClear() {
            super("continueBasketClear", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$EnhanceMealPlus;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class EnhanceMealPlus extends AnalyticsAction {
        public static final int $stable = 0;
        public static final EnhanceMealPlus INSTANCE = new EnhanceMealPlus();

        private EnhanceMealPlus() {
            super("enhanceMealPlus", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$EnhanceMealSelect;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class EnhanceMealSelect extends AnalyticsAction {
        public static final int $stable = 0;
        public static final EnhanceMealSelect INSTANCE = new EnhanceMealSelect();

        private EnhanceMealSelect() {
            super("enhanceMealSelect", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$LinkTableNow;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LinkTableNow extends AnalyticsAction {
        public static final int $stable = 0;
        public static final LinkTableNow INSTANCE = new LinkTableNow();

        private LinkTableNow() {
            super("linkTableNow", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$MyBasketClearAll;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MyBasketClearAll extends AnalyticsAction {
        public static final int $stable = 0;
        public static final MyBasketClearAll INSTANCE = new MyBasketClearAll();

        private MyBasketClearAll() {
            super("myBasketClearAll", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$MyBasketDelete;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MyBasketDelete extends AnalyticsAction {
        public static final int $stable = 0;
        public static final MyBasketDelete INSTANCE = new MyBasketDelete();

        private MyBasketDelete() {
            super("myBasketDelete", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction$MyBasketUpdateItem;", "Lcom/disney/commerce/hkdlcommercelib/constants/AnalyticsAction;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MyBasketUpdateItem extends AnalyticsAction {
        public static final int $stable = 0;
        public static final MyBasketUpdateItem INSTANCE = new MyBasketUpdateItem();

        private MyBasketUpdateItem() {
            super("myBasketUpdateItem", null);
        }
    }

    public /* synthetic */ AnalyticsAction(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public String getValue() {
        return this.value;
    }

    private AnalyticsAction(String str) {
        this.value = str;
    }
}
