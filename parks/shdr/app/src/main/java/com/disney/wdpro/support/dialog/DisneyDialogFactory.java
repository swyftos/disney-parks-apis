package com.disney.wdpro.support.dialog;

import android.app.Dialog;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/support/dialog/DisneyDialogFactory;", "", "<init>", "()V", "createDialog", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "layoutId", "", "listener", "Lcom/disney/wdpro/support/dialog/DisneyDialogFactory$OnCreatedListener;", "styleId", "canCancel", "", "OnCreatedListener", "DialogViewHolder", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DisneyDialogFactory {
    public static final DisneyDialogFactory INSTANCE = new DisneyDialogFactory();

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u000bJ+\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\u001e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u001f\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/support/dialog/DisneyDialogFactory$DialogViewHolder;", "", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "views", "Landroid/util/SparseArray;", "findViewById", "T", "viewId", "", "(I)Landroid/view/View;", "getView", "getTextView", "Landroid/widget/TextView;", "getButton", "Landroid/widget/Button;", "getImageView", "Landroid/widget/ImageView;", "getImageButton", "Landroid/widget/ImageButton;", "getEditText", "Landroid/widget/EditText;", "getCheckBox", "Landroid/widget/CheckBox;", "getRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "setStringFormat", "", "text", "", "(I[Ljava/lang/Object;)V", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DialogViewHolder {
        private final View itemView;
        private final SparseArray<View> views;

        public DialogViewHolder(View itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.itemView = itemView;
            this.views = new SparseArray<>();
        }

        private final <T extends View> T findViewById(int viewId) {
            T t = (T) this.views.get(viewId);
            if (t == null) {
                t = (T) this.itemView.findViewById(viewId);
                this.views.put(viewId, t);
            }
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.disney.wdpro.support.dialog.DisneyDialogFactory.DialogViewHolder.findViewById");
            return t;
        }

        public final Button getButton(int viewId) {
            View view = getView(viewId);
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.Button");
            return (Button) view;
        }

        public final CheckBox getCheckBox(int viewId) {
            View view = getView(viewId);
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.CheckBox");
            return (CheckBox) view;
        }

        public final EditText getEditText(int viewId) {
            View view = getView(viewId);
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.EditText");
            return (EditText) view;
        }

        public final ImageButton getImageButton(int viewId) {
            View view = getView(viewId);
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageButton");
            return (ImageButton) view;
        }

        public final ImageView getImageView(int viewId) {
            View view = getView(viewId);
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
            return (ImageView) view;
        }

        public final RecyclerView getRecyclerView(int viewId) {
            View view = getView(viewId);
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            return (RecyclerView) view;
        }

        public final TextView getTextView(int viewId) {
            View view = getView(viewId);
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
            return (TextView) view;
        }

        public final View getView(int viewId) {
            return findViewById(viewId);
        }

        public final void setStringFormat(int viewId, Object... text) {
            Intrinsics.checkNotNullParameter(text, "text");
            String string = getTextView(viewId).getText().toString();
            TextView textView = getTextView(viewId);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArrCopyOf = Arrays.copyOf(text, text.length);
            String str = String.format(string, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/dialog/DisneyDialogFactory$OnCreatedListener;", "", "onCreatedView", "", "dialog", "Landroid/app/Dialog;", "viewHolder", "Lcom/disney/wdpro/support/dialog/DisneyDialogFactory$DialogViewHolder;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnCreatedListener {
        void onCreatedView(Dialog dialog, DialogViewHolder viewHolder);
    }

    private DisneyDialogFactory() {
    }

    public final Dialog createDialog(Context context, int layoutId, int styleId, OnCreatedListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return createDialog(context, false, layoutId, styleId, listener);
    }

    public final Dialog createDialog(Context context, int layoutId, OnCreatedListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return createDialog(context, false, layoutId, 0, listener);
    }

    public final Dialog createDialog(Context context, boolean canCancel, int layoutId, int styleId, OnCreatedListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View viewInflate = LayoutInflater.from(context).inflate(layoutId, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        DisneyCustomDialog disneyCustomDialog = new DisneyCustomDialog(context, canCancel, viewInflate, styleId);
        listener.onCreatedView(disneyCustomDialog, new DialogViewHolder(viewInflate));
        return disneyCustomDialog;
    }

    public final Dialog createDialog(Context context, boolean canCancel, int layoutId, OnCreatedListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View viewInflate = LayoutInflater.from(context).inflate(layoutId, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        DisneyCustomDialog disneyCustomDialog = new DisneyCustomDialog(context, canCancel, viewInflate);
        listener.onCreatedView(disneyCustomDialog, new DialogViewHolder(viewInflate));
        return disneyCustomDialog;
    }
}
