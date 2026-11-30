package com.disney.wdpro.tangram.structure;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.tangram.TangramBuilder;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u0014*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\u00020\u0003:\u0001\u0014B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/tangram/structure/ViewCreator;", "V", "Landroid/view/View;", "", "mClz", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "view", "Landroid/view/View;", "create", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "(Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "handleException", "", "e", "Ljava/lang/Exception;", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewCreator<V extends View> {
    private static final String TAG = "ViewCreator";
    private final Class<V> mClz;
    private V view;

    public ViewCreator(Class<V> mClz) {
        Intrinsics.checkNotNullParameter(mClz, "mClz");
        this.mClz = mClz;
    }

    public static /* synthetic */ View create$default(ViewCreator viewCreator, Context context, ViewGroup viewGroup, int i, Object obj) {
        if ((i & 2) != 0) {
            viewGroup = null;
        }
        return viewCreator.create(context, viewGroup);
    }

    private final void handleException(Exception e) {
        if (TangramBuilder.isPrintLog()) {
            this.mClz.getCanonicalName();
            e.getMessage();
        }
        throw new RuntimeException(e);
    }

    public final V create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (V) create$default(this, context, null, 2, null);
    }

    public final V create(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            V vNewInstance = this.mClz.getConstructor(Context.class).newInstance(context);
            this.view = vNewInstance;
            return vNewInstance;
        } catch (IllegalAccessException e) {
            handleException(e);
            throw new RuntimeException("Failed to create View of class: " + this.mClz.getName());
        } catch (InstantiationException e2) {
            handleException(e2);
            throw new RuntimeException("Failed to create View of class: " + this.mClz.getName());
        } catch (NoSuchMethodException e3) {
            handleException(e3);
            throw new RuntimeException("Failed to create View of class: " + this.mClz.getName());
        } catch (InvocationTargetException e4) {
            handleException(e4);
            throw new RuntimeException("Failed to create View of class: " + this.mClz.getName());
        }
    }
}
