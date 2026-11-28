package CheungHoiSHuen.comp2000.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentRequestBinding;
import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentRequestFeedbackBinding;

public class RequestFeedbackFragment extends Fragment {

    private FragmentRequestFeedbackBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentRequestFeedbackBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }


    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnGotIt.setOnClickListener(v ->
                NavHostFragment.findNavController(RequestFeedbackFragment.this)
                        .navigate(R.id.action_RequestFeedbackFragment_to_MyBookingsFragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
