package CheungHoiSHuen.comp2000.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentExploreRoomsBinding;
import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentOccupiedRoomBinding;

public class OccupiedRoomFragment extends Fragment {

    private FragmentOccupiedRoomBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentOccupiedRoomBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }


    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnBackToRm.setOnClickListener(v ->
                NavHostFragment.findNavController(OccupiedRoomFragment.this)
                        .navigate(R.id.action_OccupiedRoomFragment_to_ExploreRoomsFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}
