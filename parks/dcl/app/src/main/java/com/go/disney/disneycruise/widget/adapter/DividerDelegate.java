package com.go.disney.disneycruise.widget.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R$dimen;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;

/* JADX INFO: loaded from: classes5.dex */
public class DividerDelegate implements Delegate<ViewHolder, Type> {

    public enum Type {
        FULL,
        MINI,
        MICRO
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new ViewHolder(viewGroup);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder viewHolder, Type type) {
        viewHolder.bind(type);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        View horizontalView;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.view_divider, viewGroup, false));
            this.horizontalView = this.itemView.findViewById(R$id.horizontal_view);
        }

        public void bind(Type type) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.horizontalView.getLayoutParams();
            int i = AnonymousClass1.$SwitchMap$com$go$disney$disneycruise$widget$adapter$DividerDelegate$Type[type.ordinal()];
            if (i == 1) {
                int dimensionPixelSize = this.itemView.getResources().getDimensionPixelSize(R$dimen.margin_normal);
                marginLayoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
            } else if (i == 2) {
                marginLayoutParams.width = this.itemView.getContext().getResources().getDimensionPixelSize(com.go.disney.disneycruise.R$dimen.micro_bar_width);
            } else {
                marginLayoutParams.setMargins(0, 0, 0, 0);
            }
            this.horizontalView.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.widget.adapter.DividerDelegate$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$go$disney$disneycruise$widget$adapter$DividerDelegate$Type;

        static {
            int[] iArr = new int[Type.values().length];
            $SwitchMap$com$go$disney$disneycruise$widget$adapter$DividerDelegate$Type = iArr;
            try {
                iArr[Type.MINI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$go$disney$disneycruise$widget$adapter$DividerDelegate$Type[Type.MICRO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
