package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.OnItemClickListener;
import com.disney.wdpro.profile_ui.model.AvatarTaxonomy;
import com.disney.wdpro.profile_ui.model.Character;
import com.disney.wdpro.profile_ui.model.MapperConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.service.model.Media;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001eB-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\u00152\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/CharactersAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/profile_ui/adapters/CharactersAdapter$ItemViewHolder;", "", "Lcom/disney/wdpro/profile_ui/model/Character;", "characters", "Lcom/disney/wdpro/profile_ui/model/AvatarTaxonomy;", "category", "", "categoryPosition", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/OnItemClickListener;", "listener", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/profile_ui/model/AvatarTaxonomy;ILcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/OnItemClickListener;)V", "Landroid/view/ViewGroup;", "parent", ARPlusLensActivity.VIEW_TYPE, "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/profile_ui/adapters/CharactersAdapter$ItemViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/CharactersAdapter$ItemViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "Lcom/disney/wdpro/profile_ui/model/AvatarTaxonomy;", "I", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/OnItemClickListener;", "ItemViewHolder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CharactersAdapter extends RecyclerView.h<ItemViewHolder> {

    @NotNull
    private final AvatarTaxonomy category;
    private final int categoryPosition;

    @NotNull
    private final List<Character> characters;

    @NotNull
    private final OnItemClickListener listener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/CharactersAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/CharactersAdapter;Landroid/view/View;)V", "Landroid/widget/ImageView;", "ivCharacter", "Landroid/widget/ImageView;", "getIvCharacter", "()Landroid/widget/ImageView;", "viewAvatarBackground", "Landroid/view/View;", "getViewAvatarBackground", "()Landroid/view/View;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ItemViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ImageView ivCharacter;
        final /* synthetic */ CharactersAdapter this$0;

        @NotNull
        private final View viewAvatarBackground;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull CharactersAdapter charactersAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = charactersAdapter;
            View viewFindViewById = view.findViewById(R.id.ivCharacter);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivCharacter = (ImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.viewAvatarBackground);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.viewAvatarBackground = viewFindViewById2;
        }

        @NotNull
        public final ImageView getIvCharacter() {
            return this.ivCharacter;
        }

        @NotNull
        public final View getViewAvatarBackground() {
            return this.viewAvatarBackground;
        }
    }

    public CharactersAdapter(@NotNull List<Character> list, @NotNull AvatarTaxonomy avatarTaxonomy, int i, @NotNull OnItemClickListener onItemClickListener) {
        Intrinsics.checkNotNullParameter(list, "characters");
        Intrinsics.checkNotNullParameter(avatarTaxonomy, "category");
        Intrinsics.checkNotNullParameter(onItemClickListener, "listener");
        this.characters = list;
        this.category = avatarTaxonomy;
        this.categoryPosition = i;
        this.listener = onItemClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(CharactersAdapter charactersAdapter, Character character, int i, View view) {
        charactersAdapter.listener.onItemClick(character, charactersAdapter.categoryPosition, i);
    }

    public int getItemCount() {
        return this.characters.size();
    }

    public void onBindViewHolder(@NotNull ItemViewHolder holder, final int position) {
        String url;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final Character character = this.characters.get(position);
        Media media = character.getMedia().get(MapperConstants.CHARACTER_SMALL);
        if (media == null || (url = media.getUrl()) == null) {
            url = "";
        }
        Picasso.get().load(url).placeholder(R.drawable.defaut_avatar_selector).error(R.drawable.defaut_avatar_selector).fit().transform(new com.disney.wdpro.support.widget.b()).into(holder.getIvCharacter());
        holder.getIvCharacter().setContentDescription(character.getName() + Constants.WHITE_SPACE_STRING + this.category.getName());
        holder.getViewAvatarBackground().setVisibility(character.isSelected() ? 0 : 4);
        holder.getIvCharacter().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.adapters.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CharactersAdapter.onBindViewHolder$lambda$0(this.a, character, position, view);
            }
        });
    }

    @NotNull
    public ItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.character_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ItemViewHolder(this, viewInflate);
    }
}
