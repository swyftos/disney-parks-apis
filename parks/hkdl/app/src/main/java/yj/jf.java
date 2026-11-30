package yj;

import com.baidu.mapapi.UIMsg;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class jf {
    public final a a = new a();

    public static final class a extends androidx.collection.d0<String, Boolean> {
        public a() {
            super(UIMsg.m_AppUI.MSG_CLOUD_SEARCH_RETURN_RESULT);
        }

        public final int sizeOf(Object obj, Object obj2) {
            String str = (String) obj;
            ((Boolean) obj2).getClass();
            Intrinsics.checkNotNullParameter(str, "key");
            return (str.length() * 2) + 16;
        }
    }
}
