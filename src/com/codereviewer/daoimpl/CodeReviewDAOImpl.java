package com.codereviewer.daoimpl;

import com.codereviewer.dao.CodeReviewDAO;
import com.codereviewer.dto.CodeReview;
import java.util.ArrayList;
import java.util.List;

public class CodeReviewDAOImpl implements CodeReviewDAO {
    
    @Override
    public boolean addReview(CodeReview review) {
        System.out.println("✓ Review generated for submission " + review.getSubmissionId());
        return true;
    }
    
    @Override
    public CodeReview getReviewById(int id) {
        return null;
    }
    
    @Override
    public List<CodeReview> getAllReviews() {
        return new ArrayList<>();
    }
    
    @Override
    public List<CodeReview> getReviewsBySubmissionId(int submissionId) {
        System.out.println("Would fetch reviews for submission " + submissionId);
        return new ArrayList<>();
    }
    
    @Override
    public boolean deleteReview(int id) {
        return true;
    }
}
