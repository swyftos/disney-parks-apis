package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderStackActivity;
import com.disney.wdpro.recommender.core.fragments.BackgroundFragment;
import com.disney.wdpro.recommender.core.fragments.ConflictFragment;
import com.disney.wdpro.recommender.core.fragments.CreatePartyFragment;
import com.disney.wdpro.recommender.core.fragments.DateParkSelectorFragment;
import com.disney.wdpro.recommender.core.fragments.DatePickerFragment;
import com.disney.wdpro.recommender.core.fragments.DownForMaintenanceFragment;
import com.disney.wdpro.recommender.core.fragments.ErrorFragment;
import com.disney.wdpro.recommender.core.fragments.ExperiencesNotFoundMenuFragment;
import com.disney.wdpro.recommender.core.fragments.GenerateItineraryFragment;
import com.disney.wdpro.recommender.core.fragments.GetExpeditedAccessFragment;
import com.disney.wdpro.recommender.core.fragments.GetFlexExpeditedAccessFragment;
import com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment;
import com.disney.wdpro.recommender.core.fragments.InterestsFragment;
import com.disney.wdpro.recommender.core.fragments.ItineraryFragment;
import com.disney.wdpro.recommender.core.fragments.JAMFragment;
import com.disney.wdpro.recommender.core.fragments.JoinVirtualQueueFragment;
import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.disney.wdpro.recommender.core.fragments.LottieTransitionAnimationsFragment;
import com.disney.wdpro.recommender.core.fragments.MustDoFragment;
import com.disney.wdpro.recommender.core.fragments.OpeningFragment;
import com.disney.wdpro.recommender.core.fragments.ParkSelectorFragment;
import com.disney.wdpro.recommender.core.fragments.ParkTimeFragment;
import com.disney.wdpro.recommender.core.fragments.PrePlanningFragment;
import com.disney.wdpro.recommender.core.fragments.PreferencesFragment;
import com.disney.wdpro.recommender.core.fragments.WelcomeFragment;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewDatePickerFragment;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewModalFragment;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewSelectParkFragment;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewSubMenuFragment;
import com.disney.wdpro.recommender.core.fragments.peekviews.SwapExperiencesModalFragment;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModelImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardDataModelImpl;
import com.disney.wdpro.recommender.ui.adapters.ViewPagerAdapter;
import com.disney.wdpro.recommender.ui.common.AdjustableTimeSlider;
import com.disney.wdpro.recommender.ui.common.CategoryTabMenuAdapter;
import com.disney.wdpro.recommender.ui.common.ChatWithCastFooterAdapter;
import com.disney.wdpro.recommender.ui.common.DisclaimerFooterAdapter;
import com.disney.wdpro.recommender.ui.common.GetGeniePlusItemAdapter;
import com.disney.wdpro.recommender.ui.common.RecommenderBannersAdapter;
import com.disney.wdpro.recommender.ui.conflicts.ConflictGuestAdapter;
import com.disney.wdpro.recommender.ui.conflicts.ConflictMainAdapter;
import com.disney.wdpro.recommender.ui.create_party.CreatePartyMainAdapter;
import com.disney.wdpro.recommender.ui.create_party.SelectLinkedGuestAdapter;
import com.disney.wdpro.recommender.ui.experiences.ExperiencesItemAdapter;
import com.disney.wdpro.recommender.ui.experiences.MustDoAdapter;
import com.disney.wdpro.recommender.ui.experiences.SelectedExperiencesHeaderAdapter;
import com.disney.wdpro.recommender.ui.experiences.UnavailableExperiencesItemAdapter;
import com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessItemAdapter;
import com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessMainAdapter;
import com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessStandbyItemAdapter;
import com.disney.wdpro.recommender.ui.get_ea.GetFlexExpeditedAccessItemAdapter;
import com.disney.wdpro.recommender.ui.get_ea.GetFlexExpeditedAccessStandbyItemAdapter;
import com.disney.wdpro.recommender.ui.interests.InterestsAdapter;
import com.disney.wdpro.recommender.ui.interests.InterestsItemAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryErrorHeaderAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryExistingPlanHeaderAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosContainerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosDelegateAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosListAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryMustDosParkSeparatorAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryParkHeaderAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryPlanHoursAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryPtrHeader;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryRCListAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryRecommendationsContainerAdapter;
import com.disney.wdpro.recommender.ui.itinerary.ItinerarySummaryParkAdapter;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderDelegateAdapter;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.RecommenderGeniePlusReminderDayOfAdapter;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.RecommenderGeniePlusReminderPreArrivalAdapter;
import com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueueItemAdapter;
import com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueueMainAdapter;
import com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueueStandbyItemAdapter;
import com.disney.wdpro.recommender.ui.lottie.LottieAnimation;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemAdapterTransformer;
import com.disney.wdpro.recommender.ui.park_time.ParkTimeMainAdapter;
import com.disney.wdpro.recommender.ui.park_time.SelectNextParkAdapter;
import com.disney.wdpro.recommender.ui.park_time.SelectParkAdapter;
import com.disney.wdpro.recommender.ui.peek_views.PeekViewExpeditedAccessAdapter;
import com.disney.wdpro.recommender.ui.peek_views.PeekViewGeniePlusFeaturesAdapter;
import com.disney.wdpro.recommender.ui.peek_views.PeekViewPartyAdapter;
import com.disney.wdpro.recommender.ui.peek_views.expedited_access.PeekViewExpeditedAccessItemAdapter;
import com.disney.wdpro.recommender.ui.peek_views.genie_plus_features.PeekViewGeniePlusFeaturesItemAdapter;
import com.disney.wdpro.recommender.ui.peek_views.select_park.PeekViewSelectParkMainAdapter;
import com.disney.wdpro.recommender.ui.peek_views.swap_experience.AlternateItineraryItemsCarouselAdapter;
import com.disney.wdpro.recommender.ui.widget.AlternateItineraryItemsCarousel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@RecommenderLocalScope
@Metadata(d1 = {"\u0000ª\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010*\u001a\u00020+H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010,\u001a\u00020-H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u00100\u001a\u000201H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u00102\u001a\u000203H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u00104\u001a\u000205H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u00106\u001a\u000207H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u00108\u001a\u000209H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010:\u001a\u00020;H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010<\u001a\u00020=H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010>\u001a\u00020?H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010@\u001a\u00020AH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010B\u001a\u00020CH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010D\u001a\u00020EH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010F\u001a\u00020GH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010H\u001a\u00020IH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010J\u001a\u00020KH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010L\u001a\u00020MH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010N\u001a\u00020OH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010P\u001a\u00020QH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010R\u001a\u00020SH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010T\u001a\u00020UH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010V\u001a\u00020WH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010X\u001a\u00020YH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020[H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020]H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u00104\u001a\u00020^H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010_\u001a\u00020`H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010a\u001a\u00020bH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010c\u001a\u00020dH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010e\u001a\u00020fH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010g\u001a\u00020hH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010i\u001a\u00020jH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010k\u001a\u00020lH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010m\u001a\u00020nH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010o\u001a\u00020pH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010q\u001a\u00020rH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010s\u001a\u00020tH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010u\u001a\u00020vH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010w\u001a\u00020xH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010y\u001a\u00020zH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010{\u001a\u00020|H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010}\u001a\u00020~H&J\u0011\u0010\u0004\u001a\u00020\u00052\u0007\u0010\u007f\u001a\u00030\u0080\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0093\u0001\u001a\u00030\u0094\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u009b\u0001\u001a\u00030\u009c\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u009f\u0001\u001a\u00030 \u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010¡\u0001\u001a\u00030¢\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010£\u0001\u001a\u00030¤\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010¥\u0001\u001a\u00030¦\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010§\u0001\u001a\u00030¨\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010©\u0001\u001a\u00030ª\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010«\u0001\u001a\u00030¬\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u00ad\u0001\u001a\u00030®\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010¯\u0001\u001a\u00030°\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010±\u0001\u001a\u00030²\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010³\u0001\u001a\u00030´\u0001H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010µ\u0001\u001a\u00030¶\u0001H&¨\u0006·\u0001À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/RecommenderComponent;", "", "getRecommenderDelegateAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderDelegateAdapter;", "inject", "", "recommenderStackActivity", "Lcom/disney/wdpro/recommender/core/RecommenderStackActivity;", "viewPagerAdapter", "Lcom/disney/wdpro/recommender/ui/adapters/ViewPagerAdapter;", "tabMenuAdapter", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter;", "mustDoAdapter", "Lcom/disney/wdpro/recommender/ui/experiences/MustDoAdapter;", "experiencesItemAdapter", "Lcom/disney/wdpro/recommender/ui/experiences/ExperiencesItemAdapter;", "selectedExperiencesHeaderAdapter", "Lcom/disney/wdpro/recommender/ui/experiences/SelectedExperiencesHeaderAdapter;", "unavailableExperiencesItemAdapter", "Lcom/disney/wdpro/recommender/ui/experiences/UnavailableExperiencesItemAdapter;", "lottieAnimation", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimation;", "prePlanningFragment", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "recommenderBaseFragment", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "parkSelectorFragment", "Lcom/disney/wdpro/recommender/core/fragments/ParkSelectorFragment;", "openingFragment", "Lcom/disney/wdpro/recommender/core/fragments/OpeningFragment;", "conflictFragment", "Lcom/disney/wdpro/recommender/core/fragments/ConflictFragment;", "errorFragment", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment;", "mustDoFragment", "Lcom/disney/wdpro/recommender/core/fragments/MustDoFragment;", "backgroundFragment", "Lcom/disney/wdpro/recommender/core/fragments/BackgroundFragment;", "lottieLoaderFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "lottieTransitionAnimationsFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "welcomeFragment", "Lcom/disney/wdpro/recommender/core/fragments/WelcomeFragment;", "dateParkSelectorFragment", "Lcom/disney/wdpro/recommender/core/fragments/DateParkSelectorFragment;", "peekViewDatePickerFragment", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewDatePickerFragment;", "createPartyFragment", "Lcom/disney/wdpro/recommender/core/fragments/CreatePartyFragment;", "jamFragment", "Lcom/disney/wdpro/recommender/core/fragments/JAMFragment;", "parkTimeFragment", "Lcom/disney/wdpro/recommender/core/fragments/ParkTimeFragment;", "interestsFragment", "Lcom/disney/wdpro/recommender/core/fragments/InterestsFragment;", "joinVirtualQueueFragment", "Lcom/disney/wdpro/recommender/core/fragments/JoinVirtualQueueFragment;", "getExpeditedAccessFragment", "Lcom/disney/wdpro/recommender/core/fragments/GetExpeditedAccessFragment;", "getFlexExpeditedAccessFragment", "Lcom/disney/wdpro/recommender/core/fragments/GetFlexExpeditedAccessFragment;", "getGeniePlusItemAdapter", "Lcom/disney/wdpro/recommender/ui/common/GetGeniePlusItemAdapter;", "getGeniePlusFragment", "Lcom/disney/wdpro/recommender/core/fragments/GetGeniePlusFragment;", "generateItineraryFragment", "Lcom/disney/wdpro/recommender/core/fragments/GenerateItineraryFragment;", "itineraryFragment", "Lcom/disney/wdpro/recommender/core/fragments/ItineraryFragment;", "peekViewModalFragment", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewModalFragment;", "peekViewSelectParkFragment", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSelectParkFragment;", "peekViewSubMenuFragment", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment;", "swapExperiencesModalFragment", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/SwapExperiencesModalFragment;", "downForMaintenanceFragment", "Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment;", "preferencesFragment", "Lcom/disney/wdpro/recommender/core/fragments/PreferencesFragment;", "datePickerFragment", "Lcom/disney/wdpro/recommender/core/fragments/DatePickerFragment;", "experiencesNotFoundMenuFragment", "Lcom/disney/wdpro/recommender/core/fragments/ExperiencesNotFoundMenuFragment;", "createPartyMainAdapter", "Lcom/disney/wdpro/recommender/ui/create_party/CreatePartyMainAdapter;", "selectLinkedGuestAdapter", "Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter;", "conflictMainAdapter", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter;", "conflictGuestAdapter", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter;", "Lcom/disney/wdpro/recommender/ui/park_time/ParkTimeMainAdapter;", "selectParkAdapter", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter;", "selectNextParkAdapter", "Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter;", "interestsAdapter", "Lcom/disney/wdpro/recommender/ui/interests/InterestsAdapter;", "interestsItemAdapter", "Lcom/disney/wdpro/recommender/ui/interests/InterestsItemAdapter;", "joinVirtualQueueMainAdapter", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueMainAdapter;", "joinVirtualQueueItemAdapter", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter;", "joinVirtualQueueStandbyItemAdapter", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueStandbyItemAdapter;", "getExpeditedAccessMainAdapter", "Lcom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter;", "getExpeditedAccessItemAdapter", "Lcom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessItemAdapter;", "getExpeditedAccessStandbyItemAdapter", "Lcom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessStandbyItemAdapter;", "getFlexExpeditedAccessStandbyItemAdapter", "Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessStandbyItemAdapter;", "getFlexExpeditedAccessItemAdapter", "Lcom/disney/wdpro/recommender/ui/get_ea/GetFlexExpeditedAccessItemAdapter;", "peekViewSelectParkMainAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/select_park/PeekViewSelectParkMainAdapter;", "peekViewPartyAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewPartyAdapter;", "peekViewExpeditedAccessAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewExpeditedAccessAdapter;", "peekViewExpeditedAccessItemAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/expedited_access/PeekViewExpeditedAccessItemAdapter;", "peekViewGeniePlusFeaturesAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewGeniePlusFeaturesAdapter;", "peekViewGeniePlusFeaturesItemAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/genie_plus_features/PeekViewGeniePlusFeaturesItemAdapter;", "itineraryPtrHeader", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryPtrHeader;", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "itinerarySummaryParkAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItinerarySummaryParkAdapter;", "itineraryParkHeaderAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryParkHeaderAdapter;", "itineraryExistingPlanHeaderAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryExistingPlanHeaderAdapter;", "itineraryErrorHeaderAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryErrorHeaderAdapter;", "itineraryPlanHoursAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryPlanHoursAdapter;", "itineraryRecommendationsContainerAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter;", "itineraryRecommendationsContainerAdapterViewHolder", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRecommendationsContainerAdapter$ItineraryRecommendationsContainerAdapterViewHolder;", "itineraryRCListAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryRCListAdapter;", "itineraryItemAdapterTransformer", "Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer;", "itineraryMustDosContainerAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter;", "itineraryMustDosListAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosListAdapter;", "adapterViewHolder", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosContainerAdapter$ItineraryMustDosContainerViewHolder;", "itineraryMustDosDelegateAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosDelegateAdapter;", "itineraryMustDosParkSeparatorAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryMustDosParkSeparatorAdapter;", "disclaimerFooterAdapter", "Lcom/disney/wdpro/recommender/ui/common/DisclaimerFooterAdapter;", "alternateItineraryItemsCarousel", "Lcom/disney/wdpro/recommender/ui/widget/AlternateItineraryItemsCarousel;", "alternateItineraryItemsCarouselAdapter", "Lcom/disney/wdpro/recommender/ui/peek_views/swap_experience/AlternateItineraryItemsCarouselAdapter;", "chatWithCastFooterAdapter", "Lcom/disney/wdpro/recommender/ui/common/ChatWithCastFooterAdapter;", "recommenderGenieNextPlanDataModelImpl", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModelImpl;", "adjustableTimeSlider", "Lcom/disney/wdpro/recommender/ui/common/AdjustableTimeSlider;", "recommenderBannersAdapter", "Lcom/disney/wdpro/recommender/ui/common/RecommenderBannersAdapter;", "recommenderGenieOfferCardDataModelImpl", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl;", "geniePlusReminderDayOfAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderDayOfAdapter;", "recommenderGeniePlusReminderPreArrivalAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/RecommenderGeniePlusReminderPreArrivalAdapter;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderComponent {
    @NotNull
    RecommenderDelegateAdapter getRecommenderDelegateAdapter();

    void inject(@NotNull RecommenderBaseFragment recommenderBaseFragment);

    void inject(@NotNull RecommenderStackActivity recommenderStackActivity);

    void inject(@NotNull BackgroundFragment backgroundFragment);

    void inject(@NotNull ConflictFragment conflictFragment);

    void inject(@NotNull CreatePartyFragment createPartyFragment);

    void inject(@NotNull DateParkSelectorFragment dateParkSelectorFragment);

    void inject(@NotNull DatePickerFragment datePickerFragment);

    void inject(@NotNull DownForMaintenanceFragment downForMaintenanceFragment);

    void inject(@NotNull ErrorFragment errorFragment);

    void inject(@NotNull ExperiencesNotFoundMenuFragment experiencesNotFoundMenuFragment);

    void inject(@NotNull GenerateItineraryFragment generateItineraryFragment);

    void inject(@NotNull GetExpeditedAccessFragment getExpeditedAccessFragment);

    void inject(@NotNull GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment);

    void inject(@NotNull GetGeniePlusFragment getGeniePlusFragment);

    void inject(@NotNull InterestsFragment interestsFragment);

    void inject(@NotNull ItineraryFragment itineraryFragment);

    void inject(@NotNull JAMFragment jamFragment);

    void inject(@NotNull JoinVirtualQueueFragment joinVirtualQueueFragment);

    void inject(@NotNull LottieLoaderFragment lottieLoaderFragment);

    void inject(@NotNull LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment);

    void inject(@NotNull MustDoFragment mustDoFragment);

    void inject(@NotNull OpeningFragment openingFragment);

    void inject(@NotNull ParkSelectorFragment parkSelectorFragment);

    void inject(@NotNull ParkTimeFragment parkTimeFragment);

    void inject(@NotNull PrePlanningFragment prePlanningFragment);

    void inject(@NotNull PreferencesFragment preferencesFragment);

    void inject(@NotNull WelcomeFragment welcomeFragment);

    void inject(@NotNull PeekViewDatePickerFragment peekViewDatePickerFragment);

    void inject(@NotNull PeekViewModalFragment peekViewModalFragment);

    void inject(@NotNull PeekViewSelectParkFragment peekViewSelectParkFragment);

    void inject(@NotNull PeekViewSubMenuFragment peekViewSubMenuFragment);

    void inject(@NotNull SwapExperiencesModalFragment swapExperiencesModalFragment);

    void inject(@NotNull RecommenderGenieNextPlanDataModelImpl recommenderGenieNextPlanDataModelImpl);

    void inject(@NotNull RecommenderGenieOfferCardDataModelImpl recommenderGenieOfferCardDataModelImpl);

    void inject(@NotNull ViewPagerAdapter viewPagerAdapter);

    void inject(@NotNull AdjustableTimeSlider adjustableTimeSlider);

    void inject(@NotNull CategoryTabMenuAdapter tabMenuAdapter);

    void inject(@NotNull ChatWithCastFooterAdapter chatWithCastFooterAdapter);

    void inject(@NotNull DisclaimerFooterAdapter disclaimerFooterAdapter);

    void inject(@NotNull GetGeniePlusItemAdapter getGeniePlusItemAdapter);

    void inject(@NotNull RecommenderBannersAdapter recommenderBannersAdapter);

    void inject(@NotNull ConflictGuestAdapter conflictGuestAdapter);

    void inject(@NotNull ConflictMainAdapter conflictMainAdapter);

    void inject(@NotNull CreatePartyMainAdapter createPartyMainAdapter);

    void inject(@NotNull SelectLinkedGuestAdapter selectLinkedGuestAdapter);

    void inject(@NotNull ExperiencesItemAdapter experiencesItemAdapter);

    void inject(@NotNull MustDoAdapter mustDoAdapter);

    void inject(@NotNull SelectedExperiencesHeaderAdapter selectedExperiencesHeaderAdapter);

    void inject(@NotNull UnavailableExperiencesItemAdapter unavailableExperiencesItemAdapter);

    void inject(@NotNull GetExpeditedAccessItemAdapter getExpeditedAccessItemAdapter);

    void inject(@NotNull GetExpeditedAccessMainAdapter getExpeditedAccessMainAdapter);

    void inject(@NotNull GetExpeditedAccessStandbyItemAdapter getExpeditedAccessStandbyItemAdapter);

    void inject(@NotNull GetFlexExpeditedAccessItemAdapter getFlexExpeditedAccessItemAdapter);

    void inject(@NotNull GetFlexExpeditedAccessStandbyItemAdapter getFlexExpeditedAccessStandbyItemAdapter);

    void inject(@NotNull InterestsAdapter interestsAdapter);

    void inject(@NotNull InterestsItemAdapter interestsItemAdapter);

    void inject(@NotNull ItineraryAdapter itineraryAdapter);

    void inject(@NotNull ItineraryErrorHeaderAdapter itineraryErrorHeaderAdapter);

    void inject(@NotNull ItineraryExistingPlanHeaderAdapter itineraryExistingPlanHeaderAdapter);

    void inject(@NotNull ItineraryMustDosContainerAdapter.ItineraryMustDosContainerViewHolder adapterViewHolder);

    void inject(@NotNull ItineraryMustDosContainerAdapter itineraryMustDosContainerAdapter);

    void inject(@NotNull ItineraryMustDosDelegateAdapter itineraryMustDosDelegateAdapter);

    void inject(@NotNull ItineraryMustDosListAdapter itineraryMustDosListAdapter);

    void inject(@NotNull ItineraryMustDosParkSeparatorAdapter itineraryMustDosParkSeparatorAdapter);

    void inject(@NotNull ItineraryParkHeaderAdapter itineraryParkHeaderAdapter);

    void inject(@NotNull ItineraryPlanHoursAdapter itineraryPlanHoursAdapter);

    void inject(@NotNull ItineraryPtrHeader itineraryPtrHeader);

    void inject(@NotNull ItineraryRCListAdapter itineraryRCListAdapter);

    void inject(@NotNull ItineraryRecommendationsContainerAdapter.ItineraryRecommendationsContainerAdapterViewHolder itineraryRecommendationsContainerAdapterViewHolder);

    void inject(@NotNull ItineraryRecommendationsContainerAdapter itineraryRecommendationsContainerAdapter);

    void inject(@NotNull ItinerarySummaryParkAdapter itinerarySummaryParkAdapter);

    void inject(@NotNull RecommenderGeniePlusReminderDayOfAdapter geniePlusReminderDayOfAdapter);

    void inject(@NotNull RecommenderGeniePlusReminderPreArrivalAdapter recommenderGeniePlusReminderPreArrivalAdapter);

    void inject(@NotNull JoinVirtualQueueItemAdapter joinVirtualQueueItemAdapter);

    void inject(@NotNull JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter);

    void inject(@NotNull JoinVirtualQueueStandbyItemAdapter joinVirtualQueueStandbyItemAdapter);

    void inject(@NotNull LottieAnimation lottieAnimation);

    void inject(@NotNull ItineraryItemAdapterTransformer itineraryItemAdapterTransformer);

    void inject(@NotNull ParkTimeMainAdapter parkTimeFragment);

    void inject(@NotNull SelectNextParkAdapter selectNextParkAdapter);

    void inject(@NotNull SelectParkAdapter selectParkAdapter);

    void inject(@NotNull PeekViewExpeditedAccessAdapter peekViewExpeditedAccessAdapter);

    void inject(@NotNull PeekViewGeniePlusFeaturesAdapter peekViewGeniePlusFeaturesAdapter);

    void inject(@NotNull PeekViewPartyAdapter peekViewPartyAdapter);

    void inject(@NotNull PeekViewExpeditedAccessItemAdapter peekViewExpeditedAccessItemAdapter);

    void inject(@NotNull PeekViewGeniePlusFeaturesItemAdapter peekViewGeniePlusFeaturesItemAdapter);

    void inject(@NotNull PeekViewSelectParkMainAdapter peekViewSelectParkMainAdapter);

    void inject(@NotNull AlternateItineraryItemsCarouselAdapter alternateItineraryItemsCarouselAdapter);

    void inject(@NotNull AlternateItineraryItemsCarousel alternateItineraryItemsCarousel);
}
