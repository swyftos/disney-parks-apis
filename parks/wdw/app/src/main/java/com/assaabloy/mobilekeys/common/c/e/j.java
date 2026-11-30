package com.assaabloy.mobilekeys.common.c.e;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.util.encoders.Base64;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class j {

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a extends Lambda implements Function1 {
        public static final a b = new a();

        a() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            return String.valueOf(obj);
        }
    }

    public static final class c extends Lambda implements Function1 {
        public static final c a = new c();

        c() {
            super(1);
        }

        public final /* synthetic */ Object invoke(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Intrinsics.checkNotNullParameter(entry, ResidentOffersDataFactory.EMPTY_STRING);
            StringBuilder sb = new StringBuilder();
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            byte[] bytes = sb.toString().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, ResidentOffersDataFactory.EMPTY_STRING);
            return bytes;
        }
    }

    public static /* synthetic */ String a(CharSequence charSequence, Iterable iterable) {
        a aVar = a.b;
        Intrinsics.checkNotNullParameter(charSequence, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(iterable, ResidentOffersDataFactory.EMPTY_STRING);
        return CollectionsKt.joinToString$default(iterable, charSequence, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, aVar, 30, (Object) null);
    }

    @JvmOverloads
    @NotNull
    public static final <K, V> String e(@NotNull Map<K, ? extends V> map, @NotNull Function1<? super Map.Entry<? extends K, ? extends V>, byte[]> function1) {
        Intrinsics.checkNotNullParameter(map, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(function1, ResidentOffersDataFactory.EMPTY_STRING);
        Set<Map.Entry<K, ? extends V>> setEntrySet = map.entrySet();
        SHA256Digest sHA256Digest = new SHA256Digest();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            byte[] bArr = (byte[]) function1.invoke((Map.Entry) it.next());
            sHA256Digest.update(bArr, 0, bArr.length);
        }
        byte[] bArr2 = new byte[sHA256Digest.getDigestSize()];
        sHA256Digest.doFinal(bArr2, 0);
        String base64String = Base64.toBase64String(bArr2);
        Intrinsics.checkNotNullExpressionValue(base64String, ResidentOffersDataFactory.EMPTY_STRING);
        return base64String;
    }
}
