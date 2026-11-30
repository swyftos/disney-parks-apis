package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.OnItemClickListener;
import com.disney.wdpro.profile_ui.model.AvatarTaxonomy;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001*B%\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter$CategoryViewHolder;", "", "Lcom/disney/wdpro/profile_ui/model/AvatarTaxonomy;", "categories", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/OnItemClickListener;", "itemClickListener", "Lcom/disney/wdpro/profile_ui/adapters/SelectedCharacter;", "selectedCharacter", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/OnItemClickListener;Lcom/disney/wdpro/profile_ui/adapters/SelectedCharacter;)V", "Landroid/view/ViewGroup;", "parent", "", ARPlusLensActivity.VIEW_TYPE, "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter$CategoryViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter$CategoryViewHolder;I)V", "categoryPosition", "characterPosition", "onCharacterClicked", "(II)V", "getItemCount", "()I", "Ljava/util/List;", "Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/OnItemClickListener;", "Lcom/disney/wdpro/profile_ui/adapters/SelectedCharacter;", "Landroidx/recyclerview/widget/RecyclerView$w;", "viewPool", "Landroidx/recyclerview/widget/RecyclerView$w;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "", "Lcom/disney/wdpro/profile_ui/adapters/CharactersAdapter;", "charactersAdapter", "Ljava/util/Map;", "CategoryViewHolder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvatarTaxonomyAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarTaxonomyAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n382#2,7:113\n1#3:120\n*S KotlinDebug\n*F\n+ 1 AvatarTaxonomyAdapter.kt\ncom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter\n*L\n53#1:113,7\n*E\n"})
public final class AvatarTaxonomyAdapter extends RecyclerView.h<CategoryViewHolder> {

    @NotNull
    private final List<AvatarTaxonomy> categories;

    @NotNull
    private final Map<Integer, CharactersAdapter> charactersAdapter;

    @NotNull
    private final OnItemClickListener itemClickListener;
    private RecyclerView recyclerView;

    @NotNull
    private SelectedCharacter selectedCharacter;

    @NotNull
    private final RecyclerView.w viewPool;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter$CategoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "view", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/AvatarTaxonomyAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", "avatarTaxonomyTitle", "Landroid/widget/TextView;", "getAvatarTaxonomyTitle", "()Landroid/widget/TextView;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CategoryViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView avatarTaxonomyTitle;

        @NotNull
        private final RecyclerView recyclerView;
        final /* synthetic */ AvatarTaxonomyAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CategoryViewHolder(@NotNull AvatarTaxonomyAdapter avatarTaxonomyAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = avatarTaxonomyAdapter;
            View viewFindViewById = view.findViewById(R.id.tvAvatarTaxonomyTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.avatarTaxonomyTitle = (TextView) viewFindViewById;
            RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rvHorizontal);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.recyclerView = recyclerViewFindViewById;
        }

        @NotNull
        public final TextView getAvatarTaxonomyTitle() {
            return this.avatarTaxonomyTitle;
        }

        @NotNull
        public final RecyclerView getRecyclerView() {
            return this.recyclerView;
        }
    }

    public AvatarTaxonomyAdapter(@NotNull List<AvatarTaxonomy> list, @NotNull OnItemClickListener onItemClickListener, @NotNull SelectedCharacter selectedCharacter) {
        Intrinsics.checkNotNullParameter(list, "categories");
        Intrinsics.checkNotNullParameter(onItemClickListener, "itemClickListener");
        Intrinsics.checkNotNullParameter(selectedCharacter, "selectedCharacter");
        this.categories = list;
        this.itemClickListener = onItemClickListener;
        this.selectedCharacter = selectedCharacter;
        this.viewPool = new RecyclerView.w();
        this.charactersAdapter = new LinkedHashMap();
    }

    public int getItemCount() {
        return this.categories.size();
    }

    public final void onCharacterClicked(int categoryPosition, int characterPosition) {
        SelectedCharacter selectedCharacter = this.selectedCharacter;
        if (selectedCharacter.getCharacterPosition() >= 0) {
            this.categories.get(selectedCharacter.getCategoryPosition()).getCharacters().get(selectedCharacter.getCharacterPosition()).setSelected(false);
            CharactersAdapter charactersAdapter = this.charactersAdapter.get(Integer.valueOf(selectedCharacter.getCategoryPosition()));
            if (charactersAdapter != null) {
                charactersAdapter.notifyItemChanged(selectedCharacter.getCharacterPosition());
            }
        }
        this.categories.get(categoryPosition).getCharacters().get(characterPosition).setSelected(true);
        CharactersAdapter charactersAdapter2 = this.charactersAdapter.get(Integer.valueOf(categoryPosition));
        if (charactersAdapter2 != null) {
            charactersAdapter2.notifyItemChanged(characterPosition);
        }
        this.selectedCharacter = new SelectedCharacter(categoryPosition, characterPosition);
    }

    public void onBindViewHolder(@NotNull CategoryViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AvatarTaxonomy avatarTaxonomy = this.categories.get(position);
        holder.getAvatarTaxonomyTitle().setText(avatarTaxonomy.getName());
        Map<Integer, CharactersAdapter> map = this.charactersAdapter;
        Integer numValueOf = Integer.valueOf(position);
        CharactersAdapter charactersAdapter = map.get(numValueOf);
        if (charactersAdapter == null) {
            charactersAdapter = new CharactersAdapter(avatarTaxonomy.getCharacters(), avatarTaxonomy, this.categories.indexOf(avatarTaxonomy), this.itemClickListener);
            map.put(numValueOf, charactersAdapter);
        }
        CharactersAdapter charactersAdapter2 = charactersAdapter;
        RecyclerView recyclerView = holder.getRecyclerView();
        this.recyclerView = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(((RecyclerView.g0) holder).itemView.getContext(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(false);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(charactersAdapter2);
        recyclerView.setRecycledViewPool(this.viewPool);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setItemAnimator((RecyclerView.n) null);
    }

    @NotNull
    public CategoryViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.avatar_taxonomy_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new CategoryViewHolder(this, viewInflate);
    }
}
