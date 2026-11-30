package CheungHoiSHuen.comp2000.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentExploreRoomsBinding;


public class ExploreRoomsFragment extends Fragment {

        private FragmentExploreRoomsBinding binding;

        @Override
        public View onCreateView(
                @NonNull LayoutInflater inflater, ViewGroup container,
                Bundle savedInstanceState
    ) {

            binding = FragmentExploreRoomsBinding.inflate(inflater, container, false);
            return binding.getRoot();

        }


    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
            super.onViewCreated(view, savedInstanceState);

        if (binding.btnRmToRequest !=null) {
            binding.btnRmToRequest.setOnClickListener(v ->
                    NavHostFragment.findNavController(ExploreRoomsFragment.this)
                            .navigate(R.id.action_ExploreRoomsFragment_to_RequestFragment)
            );
        }
        if (binding.btnRmToDetails !=null) {
            binding.btnRmToDetails.setOnClickListener(v ->
                    NavHostFragment.findNavController(ExploreRoomsFragment.this)
                            .navigate(R.id.action_ExploreRoomsFragment_to_OccupiedRoomFragment)
            );
        }
        }

        @Override
        public void onDestroyView() {
            super.onDestroyView();
            binding = null;
        }

    }
