package CheungHoiSHuen.comp2000.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import CheungHoiSHuen.comp2000.myapplication.databinding.FragmentApprovalRejectBinding;

public class ApprovalRejectFragment extends Fragment {

    private FragmentApprovalRejectBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentApprovalRejectBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }


    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.btnConfirmReject.setOnClickListener(v ->
                NavHostFragment.findNavController(ApprovalRejectFragment.this)
                        .navigate(R.id.action_ApprovalRejectFragment_to_Approval0Fragment)
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
