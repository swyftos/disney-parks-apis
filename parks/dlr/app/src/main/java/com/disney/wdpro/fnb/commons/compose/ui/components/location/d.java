package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;", StringUtils.EMPTY, "<init>", "()V", "a", "b", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d$a;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d$b;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class d {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d$a;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;", StringUtils.EMPTY, "iconCode", StringUtils.EMPTY, "color", "<init>", "(ILjava/lang/String;)V", "I", "b", "()I", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends d {
        public static final int $stable = 0;

        @NotNull
        private final String color;
        private final int iconCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "color");
            this.iconCode = i;
            this.color = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIconCode() {
            return this.iconCode;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d$b;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;", StringUtils.EMPTY, "value", "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends d {
        public static final int $stable = 0;

        @NotNull
        private final String contentDescription;

        @NotNull
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "value");
            Intrinsics.checkNotNullParameter(str2, "contentDescription");
            this.value = str;
            this.contentDescription = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getContentDescription() {
            return this.contentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private d() {
    }
}
