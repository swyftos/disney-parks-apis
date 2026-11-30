package com.go.disney.disneycruise.onboard.content.feature.deckplans.ui;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.widget.photoview.PhotoViewAttacher;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DeckImageFragment extends DclFragment {
    private static final String ARGS_KEY_SHIPDECK = "shipDeck";
    private static final float MAX_DECK_ZOOM_SCALE = 4.0f;
    private ImageView deckPlansImage;
    private RequestOptions glideRequestOptions;
    private RelativeLayout loader;

    @Inject
    RemoteConfig remoteConfig;
    private ShipDeck shipDeck;
    private boolean fetchFailed = true;
    private boolean isVisible = false;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static DeckImageFragment newInstance(ShipDeck shipDeck) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ARGS_KEY_SHIPDECK, shipDeck);
        DeckImageFragment deckImageFragment = new DeckImageFragment();
        deckImageFragment.setArguments(bundle);
        return deckImageFragment;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardContentComponentProvider) getActivity().getApplication()).getDclOnBoardContentComponent().newDclOnBoardDeckPlansComponent().inject(this);
        this.shipDeck = (ShipDeck) getArguments().getSerializable(ARGS_KEY_SHIPDECK);
        this.glideRequestOptions = new RequestOptions().timeout((int) this.remoteConfig.getHttpRequestConnectionTimeout()).sizeMultiplier(1.0f);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_deck_image, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.deckPlansImage = (ImageView) view.findViewById(R.id.image_deck_plans);
        this.loader = (RelativeLayout) view.findViewById(R.id.spinner_layout);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.isVisible = true;
        if (this.fetchFailed) {
            showDeckImage();
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.isVisible = false;
        hideCurrentErrorBanner();
    }

    private void showDeckImage() {
        hideServiceErrorBanner();
        showLoader();
        PhotoViewAttacher photoViewAttacher = new PhotoViewAttacher(this.deckPlansImage);
        photoViewAttacher.setMaximumScale(MAX_DECK_ZOOM_SCALE);
        photoViewAttacher.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Glide.with(this.deckPlansImage).setDefaultRequestOptions(this.glideRequestOptions).load(this.shipDeck.getImageUrl()).transition(DrawableTransitionOptions.withCrossFade(500)).listener(new RequestListener<Drawable>() { // from class: com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckImageFragment.1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                DeckImageFragment.this.fetchFailed = true;
                DeckImageFragment.this.hideLoader();
                if (!DeckImageFragment.this.isVisible) {
                    return false;
                }
                DeckImageFragment.this.showGeneralServiceErrorBanner(true);
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                DeckImageFragment.this.fetchFailed = false;
                DeckImageFragment.this.hideLoader();
                return false;
            }
        }).into(this.deckPlansImage);
        setImageContentDescription();
    }

    private void showLoader() {
        this.loader.setVisibility(0);
        this.deckPlansImage.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLoader() {
        this.loader.setVisibility(8);
        this.deckPlansImage.setVisibility(0);
    }

    private void setImageContentDescription() {
        this.deckPlansImage.setContentDescription(getString(R$string.accessibility_deck_image_active, Integer.valueOf(this.shipDeck.getNumber())));
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        hideServiceErrorBanner();
        showDeckImage();
    }
}
